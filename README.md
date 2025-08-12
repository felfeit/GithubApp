# 🐙 GithubUserApp
GitHubUserApp adalah aplikasi Android yang memanfaatkan GitHub REST API untuk menampilkan data
pengguna GitHub secara interaktif.
Kamu bisa mencari pengguna GitHub, melihat detail profil mereka, daftar repository, followers,
following, serta menyimpan pengguna favorit untuk diakses kembali dengan mudah.

## 🖼️ Tampilan Aplikasi

![Github App Preview](https://github.com/user-attachments/assets/2c7e4d44-d85f-4e14-a9a3-2e839d1e0c16)

## ✨ Fitur Utama

- 🔎 **Pencarian Pengguna** – Cari akun GitHub berdasarkan username.
- 👤 **Detail Pengguna** – Lihat profil, bio, jumlah followers, jumlah following, dan repository
  publik.
- 📂 **Daftar Repository** – Tampilkan semua repository publik pengguna beserta informasi bahasa &
  jumlah bintang.
- ❤️ **Favoritkan Pengguna** – Simpan pengguna ke daftar favorit dan kelola sesuai keinginan.
- 👥 **Followers & Following** – Lihat daftar followers dan following pengguna.5
- 🌓 **Tema Gelap** – Tampilan UI yang nyaman untuk mata dengan dark mode sesuai dengan sistem.

## 🛠️ Teknologi yang Digunakan

- **Kotlin** – Bahasa utama pengembangan aplikasi.
- **Retrofit & OkHttp** – Mengambil data dari GitHub REST API.
- **Gson** – Parsing data JSON ke model Kotlin.
- **Room Database** – Menyimpan data favorit secara lokal.
- **Hilt** – Dependency Injection yang efisien dan terstruktur.
- **Glide** – Memuat avatar pengguna dengan cepat dan hemat memori.
- **LiveData & ViewModel** – Mengelola dan mengobservasi data secara efisien.
- **Navigation Component** – Navigasi aman antar layar.
- **Material Components** – Desain modern sesuai standar Google.
