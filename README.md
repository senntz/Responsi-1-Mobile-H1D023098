# RESPONSI 1 PRAKTIKUM MOBILE

Nama       : Muhammad Fikri Firmansyah<br>
NIM        : H1D023098<br>
Shift Baru : D<br>
Shift Asal : D

## Video Demo Aplikasi
https://github.com/user-attachments/assets/d37c0838-63c0-45c8-8ebe-70e4548a7c6e

## Alur data

<p>Pada CoachActivity dan TeamActivity terdapat fungsi untuk meminta data melalui TeamViewModel yaitu fungsi loadTeam().
Saat fungsi ini dijalankan akan mengambil 2 parameter yaitu id team dan API key yang dikirimkan ke TeamViewModel untuk mendapatkan data dari API.
Respon akan ditampung/disimpan pada LiveData yang jika terjadi perubahan pada nilainya maka tampilan akan diperbarui otomatis.
Pada CoachActivity, data pelatih seperti nama, tanggal lahir, dan kewarganegaraan ditampilkan, sedangkan pada TeamActivity, daftar pemain ditampilkan dalam RecyclerView menggunakan TeamAdapter.
Jika terjadi kesalahan saat memuat data, pesan error akan muncul di layar atau melalui notifikasi Toast.</p>
