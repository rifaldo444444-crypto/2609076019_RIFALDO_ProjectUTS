# 2609076019_RIFALDO_ProjectUTS
LATAR BELAKANG

Bank sampah merupakan salah satu kegiatan pengelolaan sampah yang bertujuan mengurangi jumlah sampah sekaligus memberikan nilai ekonomi bagi masyarakat. Melalui kegiatan ini, sampah yang masih dapat didaur ulang, seperti plastik, kertas, dan logam, dapat dikumpulkan dan ditukarkan menjadi sejumlah uang yang dicatat sebagai tabungan.

Dalam proses pengelolaannya, perhitungan nilai sampah berdasarkan jenis dan beratnya perlu dilakukan secara teliti agar jumlah tabungan dapat diketahui dengan benar. Perhitungan secara manual berpotensi membutuhkan waktu lebih lama, terutama apabila terdapat banyak jenis sampah dan setoran yang dilakukan berulang kali.

Oleh karena itu, dibuat program Kalkulator Tabungan Bank Sampah menggunakan bahasa pemrograman Java. Program ini bertujuan membantu menghitung nilai setoran berdasarkan jenis dan berat sampah, menambahkan hasil setoran ke saldo tabungan, serta menampilkan jumlah saldo yang telah terkumpul. Program dilengkapi dengan menu pilihan, percabangan, perulangan, dan validasi input agar proses perhitungan dapat berjalan secara sistematis.

ALGORITMA

Algoritma Kalkulator Bank Sampah
1.	Mulai.
2.	Deklarasikan variabel pilihan, jenis sampah, berat sampah, tarif, hasil setoran, dan saldo tabungan.
3.	Tetapkan saldo awal sebesar Rp0.
4.	Tampilkan menu utama yang terdiri dari:
   
    a.	Tambah tabungan.
  	
    b.	Lihat saldo.
  	
    c.	Lihat daftar harga sampah.
  	
    d.	Keluar.
6.	Masukkan pilihan menu.
7.	Jika memilih menu 1, tampilkan pilihan jenis sampah, yaitu plastik, kertas, dan logam.
8.	Masukkan jenis sampah yang akan disetorkan.
9.	Tentukan harga sampah berdasarkan jenisnya:
    
    a.	Plastik sebesar Rp2.000/kg.
  	
    b.	Kertas sebesar Rp1.500/kg.
  	
    c.	Logam sebesar Rp5.000/kg.
11.	Jika jenis sampah tidak sesuai dengan pilihan, tampilkan pesan kesalahan dan kembali ke menu utama.
12.	Jika jenis sampah valid, masukkan berat sampah dalam kilogram.
13.	Jika berat sampah kurang dari atau sama dengan nol, tampilkan pesan kesalahan dan kembali ke menu utama.
14.	Jika berat sampah valid, hitung nilai setoran dengan mengalikan berat sampah dengan tarif per kilogram.
15.	Tambahkan nilai setoran ke saldo tabungan.
16.	Tampilkan nilai setoran dan saldo tabungan terbaru.
17.	Jika memilih menu 2, tampilkan jumlah saldo tabungan.
18.	Jika memilih menu 3, tampilkan daftar harga setiap jenis sampah.
19.	Jika memilih menu 4, tampilkan pesan bahwa program telah selesai.
20.	Jika pilihan menu tidak sesuai, tampilkan pesan kesalahan.
21.	Ulangi proses dari menu utama selama pilihan bukan 4.
22.	Selesai.

FLOWCHART

<img width="706" height="1454" alt="image" src="https://github.com/user-attachments/assets/f0de273d-5662-4747-8d65-fce2112e8c5c" />



