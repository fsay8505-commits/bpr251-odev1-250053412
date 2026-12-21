
BPR 251 – Mobil Uygulama Geliştirme | Ödev 1: Kitaplığım (XML)


Öğrenci Kimlik Bilgileri


Alan	Bilgi
Ders Kodu
	BPR 251
Ders Adı
	Mobil Uygulama Geliştirme
Dönem
	2026-2027 Güz
Öğretim Elemanı
	Öğr. Gör. Hüseyin Umut Yüksel
Ödev No
	Ödev 1
Ödev Adı
	Kitaplığım (XML)
Öğrenci Adı Soyadı
	Furkan Say
Öğrenci No
	250053412
Program
	Bilgisayar Programcılığı
GitHub Kullanıcı Adı
	fsay8505-commits
GitHub Repo Linki
	https://github.com/fsay8505-commits/bpr251-odev1-250053412


Proje Hakkında

Kitaplığım, Kotlin programlama dili ve XML arayüz bileşenleri kullanılarak geliştirilmiş bir Android mobil uygulamasıdır. Kullanıcıların kitap ekleyebilmesine, kitaplarını türlerine (Roman, Bilim, Tarih) göre filtreleyebilmesine, okuma ilerlemesini yüzdelik olarak takip etmesine ve tamamlanan kitapları puanlamasına olanak tanır.

Temel Özellikler

• Kategori Filtreleme ve İstatistikler: RadioGroup ile kategori bazlı anlık filtreleme, toplam kitap, okunan kitap ve toplam okunan sayfa sayısı hesaplama.
• Dinamik Listeleme: RecyclerView ve özel KitapAdapter yapısı ile akıcı kitap listesi.
• Veri Doğrulama (Validation): Boş bırakılan form alanları ve toplam sayfa sayısını aşan geçersiz girişler için EditText hata kontrolleri.
• Ekranlar Arası İletişim: ActivityResultLauncher ile yeni kitap ekleme/güncelleme sonrası ana listeyi senkronize etme.
• Dış Uygulama Etkileşimi (Implicit Intent): Kitap detaylarını paylaşma (ACTION_SEND) ve Google üzerinden arama (ACTION_VIEW).
• Yaşam Döngüsü Takibi: KitapDetayActivity üzerinde YasamDongusu etiketiyle Logcat durum izleme.

Proje Yapısı (com.furkansay.kitapligim)

• Kitap.kt: Kitap veri modeli ve okuma yüzdesi hesaplama metotları.
• KitapDeposu.kt: Uygulama içi veri listesi ve CRUD işlemleri.
• KitapAdapter.kt: RecyclerView liste bağlayıcı sınıfı.
• MainActivity.kt: Ana liste, filtreleme ve genel istatistik ekranı.
• KitapEkleActivity.kt: Yeni kitap ekleme formu.
• KitapDetayActivity.kt: İlerleme güncelleme, puanlama, silme ve paylaşım ekranı.
