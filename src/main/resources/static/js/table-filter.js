document.addEventListener('DOMContentLoaded', function () {
 const input=document.getElementById('tableSearch'), type=document.getElementById('typeFilter'), date=document.getElementById('dateFilter'), table=document.getElementById('txTable'); if(!table)return;
 function apply(){const q=(input?.value||'').trim().toLowerCase(),t=(type?.value||'').toLowerCase(),d=date?.value||'';table.querySelectorAll('tbody tr').forEach(row=>{const text=row.innerText.toLowerCase(),rowType=(row.dataset.type||'').toLowerCase(),rowDate=row.dataset.date||'';row.hidden=!(text.includes(q)&&(!t||rowType===t)&&(!d||rowDate===d));});}
 [input,type,date].forEach(el=>el?.addEventListener('input',apply));
});
