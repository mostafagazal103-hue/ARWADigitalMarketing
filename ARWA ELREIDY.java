/************ configuration & data ************/
const logoSrc = "https://i.postimg.cc/VSCp6Wdv/logo.png"; // استبدل لو عندك لوجو مباشر آخر
document.getElementById('logo').src = logoSrc;

const phoneWA = "+201092064178";

// Services data with translations
const services = [
  { key:'s1', img:"https://cdn.alweb.com/thumbs/altaswieq/article/fit710x532/%D8%A3%D9%87%D9%85-%D8%A7%D9%84%D9%85%D8%B9%D9%84%D9%88%D9%85%D8%A7%D8%AA-%D8%B9%D9%86-%D8%A7%D9%84%D8%AA%D8%B3%D9%88%D9%8A%D9%82.jpg",
    title:{ar:"توثيق الصفحات",en:"Page Verification"},
    short:{ar:"نساعدك تحصل على العلامة الزرقاء بسرعة وبأمان.",en:"We help you get verified quickly and securely."},
    long:{ar:"خدمة توثيق الصفحات الرسمية على فيسبوك وإنستجرام: تجهيز المستندات، كتابة البيانات، ومتابعة الطلب للحصول على العلامة الزرقاء.",en:"Official page verification service for Facebook & Instagram: document prep, application writing and follow-up to obtain the blue badge."}
  },
  { key:'s2', img:"https://www.aljazeera.net/wp-content/uploads/2023/05/shutterstock_2284318457-1683109861.jpg?resize=770%2C513&quality=80",
    title:{ar:"فيديوهات وصور بالذكاء الاصطناعي",en:"AI Videos & Images"},
    short:{ar:"محتوى عصري وجذاب بتقنية AI.",en:"Modern visual content produced with AI."},
    long:{ar:"تصميم فيديوهات قصيرة وصور احترافية باستخدام تقنيات AI: سيناريو، مونتاج، وصوتيات جاهزة للنشر.",en:"Create short AI-driven videos and images: scripts, editing and audio tailored for publishing."}
  },
  { key:'s3', img:"https://cdn.salla.sa/AxnBB/Gt49XrmjLRIrA1YvjSuEPee2XK0f1uROBDQBa5zI.jpg",
    title:{ar:"زيادة تفاعل ومتابعين",en:"Engagement & Followers"},
    short:{ar:"نرفع تواجدك ونزود التفاعل الطبيعي.",en:"Grow your presence and increase organic engagement."},
    long:{ar:"خطة نمو متكاملة: محتوى، هاشتاج، ترويج مدفوع مستهدف، وتحليل الأداء لزيادة المتابعين الحقيقيين.",en:"Full growth strategy: content plan, targeted promotions and analytics to increase real followers."}
  },
  { key:'s4', img:"https://qtoof.academy/wp-content/uploads/2021/03/graphic-design-1.png",
    title:{ar:"تصميم جرافيك",en:"Graphic Design"},
    short:{ar:"تصميمات إبداعية تصل للعميل بشكل مؤثر.",en:"Creative designs that resonate with customers."},
    long:{ar:"هوية بصرية، شعارات، بوستات وإعلانات مُصممة لتوصيل رسالة علامتك بوضوح.",en:"Brand identity, logos, posts and ad creatives designed to deliver your brand message clearly."}
  },
  { key:'s5', img:"https://ibsacademy.org/U/a/cybersecurity.jpg",
    title:{ar:"أمن سيبراني",en:"Cybersecurity"},
    short:{ar:"حماية حساباتك وموقعك من الاختراقات.",en:"Protect your accounts and site from breaches."},
    long:{ar:"فحص الثغرات، تركيب أنظمة حماية، وإجراءات استجابة سريعة عند أي تهديد.",en:"Vulnerability scans, protection systems and rapid incident response."}
  },
  { key:'s6', img:"https://www.alrab7on.com/wp-content/uploads/2018/05/%D8%A5%D9%86%D8%B4%D8%A7%D8%A1-%D9%85%D9%88%D9%82%D8%B9-%D8%A5%D9%84%D9%83%D8%AA%D8%B1%D9%88%D9%86%D9%8A.png",
    title:{ar:"إنشاء ويب سايت",en:"Website Development"},
    short:{ar:"مواقع احترافية سريعة الاستجابة لكل الأجهزة.",en:"Responsive professional websites for all devices."},
    long:{ar:"تصميم وبناء مواقع مخصصة مع تحسين SEO وسرعة تحميل وتجربة مستخدم ممتازة.",en:"Custom websites with SEO optimization, fast loading and excellent UX."}
  },
  { key:'s7', img:"https://boldbrand.co/wp-content/uploads/2025/04/%D9%85%D8%A7-%D9%87%D9%88-%D8%A7%D9%84%D9%85%D9%88%D8%A8%D8%A7%D9%8A%D9%84-%D8%A7%D8%A8%D9%84%D9%83%D9%8A%D8%B4%D9%86%D8%9F.webp",
    title:{ar:"موبايل أبلكيشن",en:"Mobile Applications"},
    short:{ar:"تطبيقات ذكية وسهلة الاستخدام لعملائك.",en:"Smart, easy-to-use mobile apps."},
    long:{ar:"تطوير تطبيقات iOS و Android مع تكامل APIs وأنظمة الدفع وتجربة مستخدم مميزة.",en:"iOS & Android apps with API integrations, payments and great UX."}
  },
  { key:'s8', img:"https://nafezly-production.fra1.cdn.digitaloceanspaces.com/uploads/services/43606_63d1140279b8b_1674646530.webp",
    title:{ar:"إدارة صفحات",en:"Page Management"},
    short:{ar:"فريق متخصص يوميًا لإدارة المحتوى والردود.",en:"Daily professional content & reply management."},
    long:{ar:"إعداد خطة محتوى، النشر، الردود، وتقارير أداء شهرية لتحسين نتائجك.",en:"Content calendars, posting, replies and monthly performance reports."}
  },
  { key:'s9', img:"https://i.postimg.cc/DmMv4pZn/logo.png",
    title:{ar:"ميديا باير",en:"Media Buyer"},
    short:{ar:"إعلانات دقيقة تستهدف جمهورك الصحيح.",en:"Precise ads targeting your right audience."},
    long:{ar:"تصميم وإدارة حملات على فيسبوك وجوجل مع اختبارات A/B وتحسين تكلفة الاكتساب.",en:"Ad campaigns on FB & Google with A/B testing and CPA optimization."}
  },
  { key:'s10', img:"https://blog.naseej.com/hs-fs/hubfs/Data%20analytics.jpg?width=1500&height=938&name=Data%20analytics.jpg",
    title:{ar:"تحليل بيانات",en:"Data Analytics"},
    short:{ar:"نحلل بياناتك ونستخرج رؤى تساعدك في قراراتك التسويقية.",en:"We analyze data to extract insights for better marketing decisions."},
    long:{ar:"تحليل شامل للبيانات: تقارير، لوحات قياس KPI، وتوصيات مبنية على أرقام لرفع أداء الحملات.",en:"Comprehensive data analysis: reports, KPIs dashboards and data-driven recommendations."}
  }
];

// UI strings translations
const ui = {
  ar:{
    servicesTitle:"خدماتنا",
    learnMore:"تعرف أكثر",
    close:"إغلاق",
    requestWA:"اطلب الخدمة عبر واتساب",
    customersTitle:"آراء العملاء",
    contactTitle:"تواصل معنا",
    sendMsg:"إرسال",
    inboxTitle:"رسائل التواصل",
    emptyInbox:"لا توجد رسائل بعد."
  },
  en:{
    servicesTitle:"Our Services",
    learnMore:"Learn more",
    close:"Close",
    requestWA:"Request via WhatsApp",
    customersTitle:"Customer Reviews",
    contactTitle:"Contact Us",
    sendMsg:"Send",
    inboxTitle:"Contact Messages",
    emptyInbox:"No messages yet."
  }
};

let curLang = 'ar'; // default
document.getElementById('langSelect').value = 'ar';
document.getElementById('year').innerText = new Date().getFullYear();

/************ render services ************/
const servicesGrid = document.getElementById('servicesGrid');
function renderServices(){
  servicesGrid.innerHTML = '';
  services.forEach(s=>{
    const card = document.createElement('article');
    card.className = 'card';
    card.innerHTML = `
      <img src="${s.img}" alt="${s.title[curLang]}">
      <div class="content">
        <h3>${s.title[curLang]}</h3>
        <p>${s.short[curLang]}</p>
        <div class="actions"><button class="link-btn" data-key="${s.key}">${ui[curLang].learnMore}</button></div>
      </div>
    `;
    servicesGrid.appendChild(card);
  });

  // attach click handlers
  document.querySelectorAll('.link-btn').forEach(b=>{
    b.addEventListener('click', (e)=>{
      const key = e.currentTarget.getAttribute('data-key');
      openModal(key);
    });
  });
}

/************ modal behaviour ************/
const modal = document.getElementById('modal');
const modalImg = document.getElementById('modalImg');
const modalTitle = document.getElementById('modalTitle');
const modalDesc = document.getElementById('modalDesc');
const modalWA = document.getElementById('modalWhatsapp');
const modalClose = document.getElementById('modalClose');

function openModal(key){
  const s = services.find(x=>x.key===key);
  if(!s)return;
  modalImg.src = s.img;
  modalTitle.innerText = s.title[curLang];
  modalDesc.innerText = s.long[curLang];
  modalWA.onclick = () => {
    const text = encodeURIComponent((curLang==='ar' ? 'أريد الاستعلام عن: ' : 'I want to inquire about: ') + s.title[curLang]);
    window.open(`https://wa.me/${phoneWA.replace(/\D/g,'')}?text=${text}`, '_blank');
  };
  modal.classList.add('open');
  modal.setAttribute('aria-hidden','false');
}
modalClose.addEventListener('click', ()=>{ modal.classList.remove('open'); modal.setAttribute('aria-hidden','true');});
modal.addEventListener('click', (ev)=>{ if(ev.target===modal) modalClose.click(); });
document.addEventListener('keydown',(e)=>{ if(e.key==='Escape') modalClose.click(); });

/************ theme toggle ************/
const themeBtn = document.getElementById('themeBtn');
themeBtn.addEventListener('click', ()=>{
  document.body.classList.toggle('light');
});

/************ language toggle ************/
const langSelect = document.getElementById('langSelect');
langSelect.addEventListener('change',(e)=>{
  curLang = e.target.value;
  applyLanguage();
});
function applyLanguage(){
  renderServices();
  document.getElementById('servicesTitle').innerText = ui[curLang].servicesTitle;
  document.getElementById('testTitle').innerText = (curLang==='ar' ? 'آراء عملائنا' : 'Customer Reviews');
  document.getElementById('contactTitle').innerText = (curLang==='ar' ? 'تواصل معنا' : 'Contact Us');
  document.getElementById('brandTitle').innerText = 'ARWA ELREIDY - Digital Marketing';

  if(curLang==='en'){
    document.getElementById('testimonialText').innerHTML = '<p>"Excellent service and rapid execution!"</p><h4>- Ahmed Mohamed</h4>';
    document.getElementById('contactSend').innerText = ui.en.sendMsg;
  } else {
    document.getElementById('testimonialText').innerHTML = '<p>"خدمة ممتازة جدًا وساعدونا نوثق صفحتنا بسرعة!"</p><h4>- أحمد محمد</h4>';
    document.getElementById('contactSend').innerText = ui.ar.sendMsg;
  }

  modalWA.innerText = ui[curLang].requestWA;
  modalClose.innerText = ui[curLang].close;
}

/************ contact form (local save) ************/
const contactForm = document.getElementById('contactForm');
contactForm.addEventListener('submit',(e)=>{
  e.preventDefault();
  const name = document.getElementById('cname').value.trim();
  const email = document.getElementById('cemail').value.trim();
  const msg = document.getElementById('cmsg').value.trim();
  if(!name||!email||!msg){ alert(curLang==='ar' ? 'من فضلك املأ كل الحقول' : 'Please fill all fields'); return; }
  const msgs = JSON.parse(localStorage.getItem('arwa_msgs')||'[]');
  msgs.unshift({name,email,msg,ts:new Date().toISOString()});
  localStorage.setItem('arwa_msgs',JSON.stringify(msgs));
  alert(curLang==='ar' ? '✅ تم إرسال رسالتك بنجاح!' : '✅ Your message was sent!');
  contactForm.reset();
  refreshInboxList();
});

/************ inbox panel ************/
const inboxPanel = document.getElementById('inboxPanel');
const openInbox = document.getElementById('openInbox');
const closeInbox = document.getElementById('closeInbox');
const messagesList = document.getElementById('messagesList');
const clearMsgsBtn = document.getElementById('clearMsgs');

openInbox.addEventListener('click', ()=>{ inboxPanel.classList.add('open'); refreshInboxList(); });
closeInbox.addEventListener('click', ()=>{ inboxPanel.classList.remove('open'); });
clearMsgsBtn.addEventListener('click', ()=>{
  if(confirm(curLang==='ar' ? 'هل تريد مسح كل الرسائل؟' : 'Clear all messages?')){ localStorage.removeItem('arwa_msgs'); refreshInboxList(); }
});

function refreshInboxList(){
  const msgs = JSON.parse(localStorage.getItem('arwa_msgs')||'[]');
  messagesList.innerHTML = '';
  if(msgs.length===0){ messagesList.innerHTML = `<div style="color:var(--muted)">${ui[curLang].emptyInbox}</div>`; return; }
  msgs.forEach(m=>{
    const d = document.createElement('div'); d.className='msg-item';
    d.innerHTML = `<strong>${escapeHtml(m.name)}</strong> · <small style="color:var(--muted)">${new Date(m.ts).toLocaleString()}</small><div style="margin-top:6px">${escapeHtml(m.msg)}<br/><small style="color:var(--muted)">${escapeHtml(m.email)}</small></div>`;
    messagesList.appendChild(d);
  });
}
function escapeHtml(s){ return String(s).replace(/[&<>"']/g, (m)=>({ '&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;' })[m]); }

/************ testimonials rotation ************/
const testimonials = [
  {ar:'خدمة ممتازة جدًا وساعدونا نوثق صفحتنا بسرعة!',en:'Excellent service — helped us get verified fast!','author':'أحمد محمد'},
  {ar:'تصميمات إبداعية وزودوا التفاعل بشكل كبير.',en:'Creative designs and great engagement results.','author':'متجر أونلاين'},
  {ar:'التعامل محترف والنتائج ظهرت بسرعة.',en:'Professional team — results appeared quickly.','author':'سارة علي'}
];
let tIndex = 0;
function rotateTestimonial(){
  const it = testimonials[tIndex];
  const wrap = document.getElementById('testimonialText');
  wrap.innerHTML = `<p>"${it[curLang] || it.ar}"</p><h4>- ${it.author}</h4>`;
  tIndex = (tIndex+1) % testimonials.length;
}
setInterval(rotateTestimonial,4000);
rotateTestimonial();

/************ chatbot logic ************/
const openBotBtn = document.getElementById('openBot');
const chatWindow = document.getElementById('chatWindow');
const chatBody = document.getElementById('chatBody');
const chatInput = document.getElementById('chatInput');
const chatSend = document.getElementById('chatSend');

openBotBtn.addEventListener('click', ()=>{ chatWindow.style.display = chatWindow.style.display==='flex' ? 'none' : 'flex'; chatWindow.style.flexDirection='column'; });
chatSend.addEventListener('click', handleChatSend);
chatInput.addEventListener('keydown', (e)=>{ if(e.key==='Enter') handleChatSend(); });

function handleChatSend(){
  const text = chatInput.value.trim();
  if(!text) return;
  appendChat('user', text);
  chatInput.value='';
  setTimeout(()=>{ 
    const t = text.toLowerCase();
    let reply = curLang==='ar' ? '🤝 شكرًا لتواصلك! فريقنا سيرد عليك قريبًا.' : '🤝 Thanks — our team will reply soon.';
    if(t.includes('سعر')||t.includes('تكلفة')||t.includes('price')||t.includes('cost')) reply = curLang==='ar' ? '📌 الأسعار تختلف حسب الخدمة، أرسل اسم الخدمة وسنرسل عرض سعر.' : '📌 Prices vary by service; tell us the service name for a quote.';
    else if(t.includes('توثيق')||t.includes('verify')||t.includes('verification')) reply = curLang==='ar' ? '✅ نقوم بخدمة توثيق الصفحات — ارسل رابط صفحتك لنبدأ.' : '✅ We provide page verification — send your page link to get started.';
    else if(t.includes('واتساب')||t.includes('wa')) reply = (curLang==='ar' ? '📞 يمكنك التواصل الآن عبر واتساب: ' : 'You can contact us on WhatsApp: ') + phoneWA;
    appendChat('bot', reply);
  },700);
}
function appendChat(sender, text){
  const el = document.createElement('div');
  el.style.marginBottom='10px';
  if(sender==='user') el.innerHTML = `<div style="text-align:left;color:var(--muted)"><strong>أنت:</strong> ${escapeHtml(text)}</div>`;
  else el.inner
