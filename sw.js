const CACHE_NAME = "khudhu-anni-v1.6.4";
const ASSETS = [
  "./",
  "./index.html",
  "./manifest.json",
  "./version.json",
  "./icons/icon-192.png",
  "./icons/icon-512.png",
  "./icons/icon-maskable-512.png",
  "./img/splash_bg.jpg",
  "./img/mataf.jpg",
  "./img/masa.jpg",
  "./img/mashair.jpg",
  "./audio/en_hajj_d10.mp3",
  "./audio/en_hajj_d11.mp3",
  "./audio/en_hajj_d14.mp3",
  "./audio/en_hajj_d8.mp3",
  "./audio/en_hajj_d9.mp3",
  "./audio/en_hajj_d9n.mp3",
  "./audio/en_sim_miqat.mp3",
  "./audio/en_sim_sai_marwah.mp3",
  "./audio/en_sim_sai_safa.mp3",
  "./audio/en_sim_tawaf_end.mp3",
  "./audio/en_sim_tawaf_hijr.mp3",
  "./audio/en_sim_tawaf_start.mp3",
  "./audio/hajj_d10_ar.mp3",
  "./audio/hajj_d11_ar.mp3",
  "./audio/hajj_ifadah_ar.mp3", "./audio/hajj_d14_ar.mp3",
  "./audio/hajj_d8_ar.mp3",
  "./audio/hajj_d9_ar.mp3",
  "./audio/hajj_d9n_ar.mp3",
  "./audio/manasik_arafah.mp3",
  "./audio/manasik_hajar.mp3",
  "./audio/manasik_ramy.mp3",
  "./audio/manasik_safa.mp3",
  "./audio/manasik_talbiyah.mp3",
  "./audio/manasik_tawaf_note.mp3",
  "./audio/sim_hajj_sites_ar.mp3",
  "./audio/sim_miqat_ar.mp3",
  "./audio/sim_sai_full_ar.mp3",
  "./audio/sim_sai_marwah_ar.mp3",
  "./audio/sim_sai_safa_ar.mp3",
  "./audio/sim_tawaf_end_ar.mp3",
  "./audio/sim_tawaf_hijr_ar.mp3",
  "./audio/sim_tawaf_start_ar.mp3"
];
self.addEventListener("install", e => { e.waitUntil(caches.open(CACHE_NAME).then(c => c.addAll(ASSETS))); self.skipWaiting(); });
self.addEventListener("activate", e => { e.waitUntil(caches.keys().then(ks => Promise.all(ks.filter(k => k !== CACHE_NAME).map(k => caches.delete(k))))); self.clients.claim(); });
self.addEventListener("fetch", e => {
  if (e.request.url.includes("version.json")) {
    e.respondWith(fetch(e.request).catch(() => caches.match(e.request)));
    return;
  }
  e.respondWith(caches.match(e.request).then(r => r || fetch(e.request)));
});
