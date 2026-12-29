export default {
 async fetch(request, env) {
  const origin=request.headers.get("Origin");
  const allowed=env.FRONTEND_ORIGIN;
  const headers={"Content-Type":"application/json","Cache-Control":"no-store","Vary":"Origin"};
  if(origin===allowed) headers["Access-Control-Allow-Origin"]=allowed;
  const reply=(body,status=200)=>new Response(JSON.stringify(body),{status,headers});
  if(origin && origin!==allowed) return reply({error:"Origin not allowed"},403);
  const url=new URL(request.url);
  if(request.method!=="GET") return reply({error:"Method not allowed"},405);
  if(url.pathname==="/health") return reply({ok:true,configured:!!env.YOUTUBE_API_KEY});
  if(url.pathname!=="/search") return reply({error:"Not found"},404);
  const q=(url.searchParams.get("q")||"").trim();
  if(!q||q.length>120) return reply({error:"Query must contain 1–120 characters"},400);
  if(!env.YOUTUBE_API_KEY) return reply({error:"Search service not configured"},503);
  const ip=request.headers.get("CF-Connecting-IP")||"unknown";
  if(!env.SEARCH_LIMITER) return reply({error:"Rate limiter not configured"},503);
  const limit=await env.SEARCH_LIMITER.limit({key:ip});
  if(!limit.success) return reply({error:"Too many searches; try again shortly"},429);
  const upstream=new URL("https://www.googleapis.com/youtube/v3/search");
  upstream.search=new URLSearchParams({part:"snippet",type:"video",videoCategoryId:"10",videoEmbeddable:"true",videoSyndicated:"true",maxResults:"15",q,key:env.YOUTUBE_API_KEY});
  try {
   const res=await fetch(upstream);
   if(!res.ok) return reply({error:"YouTube search unavailable or quota exhausted"},res.status===429?429:502);
   const data=await res.json();
   return reply({items:(data.items||[]).filter(x=>x.id?.videoId).map(x=>({id:x.id.videoId,title:x.snippet.title,artist:x.snippet.channelTitle,thumbnail:x.snippet.thumbnails?.medium?.url||""}))});
  } catch {return reply({error:"Search provider unavailable"},502);}
 }
};