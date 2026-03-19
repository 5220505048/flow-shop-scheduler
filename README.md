# Flow Shop Scheduling Optimizer (Akış Tipi Çizelgeleme)

Bu proje, üretim yönetimi ve operasyonel araştırmaların temel problemlerinden biri olan Flow Shop Scheduling problemini, Dinamik Programlama (Dynamic Programming) yöntemlerini kullanarak optimize eden Java tabanlı bir yazılımdır.

## 🚀 Projenin Amacı
Birden fazla işin, belirli bir makine sırasına göre en kısa sürede (Makespan) nasıl tamamlanacağını hesaplar. Amacımız, toplam işlem süresini ve makineler arası geçiş maliyetlerini minimize ederek sistem verimliliğini en üst düzeye çıkarmaktır.

## 🛠 Teknik Yaklaşım
- **Algoritma:** Dinamik Programlama (Memoization/Bellekleme)
- **Zaman Karmaşıklığı:** $$O(N \cdot M^2)$$— Burada $N$ iş sayısını, $M$ ise makine sayısını temsil eder.
- **Programlama Dili:** Java

## 📊 Algoritma Mantığı (Logic Overview)
Algoritma, her bir dp[i][j] hücresinin; önceki tüm makine durumlarını dikkate alarak, $i$. işin $j$. makinede tamamlanması için gereken minimum maliyeti temsil ettiği bir Dinamik Programlama (DP) tablosu inşa eder.
Durum Tanımı (State): dp[i][j], mevcut işin tamamlanma süresini ve önceki makinelerden gelen bekleme maliyetlerini optimize eder.

Optimizasyon Hedefi: Tablo tamamlandığında, son işin son makinedeki değeri bize sistemin en optimal tamamlanma süresini (Makespan) verir.

```java
// Core logic:
int cost = dp[i - 1][k] + transitionCost[k][j] + times[i][j];
dp[i][j] = Math.min(dp[i][j], cost);
💻 Kurulum ve Çalıştırma
Projeyi bilgisayarınıza indirin: git clone [repo-linki]

Proje dizinine gidin ve derleyin: javac Main.java

Uygulamayı başlatın: java Main
