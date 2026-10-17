package com.spire.presentation.packages;

@sprtea
public class sprbzo {
   private sprpap spr_u2018_;
   private int spr_u2020_;
   private sprbvo spr_u2026_;
   private sprwbp spr_u203C_ = sprwbp.spr_u2508_;
   private byte[] spr_u201D_;
   private sprsuo spr_u2031_;

   @sprtea
   public void spr_u2503__u2517_/* $VF was: spr┃┗ */(sprbvo sprbvo) {
      if (this.spr_u2593__u2517_/* $VF was: spr▓┗ */()) {
         throw new IllegalArgumentException(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("ha_m^aH$\\eXpIvB$OeBjCp\flMrI$|mT@MpM*"));
      }

      this.spr_u2026_ = sprbvo;
   }

   @sprtea
   public sprbzo(int i) {
      this.spr_u2020_ = i;
   }

   @sprtea
   public void spr_u2590__u2517_/* $VF was: spr▐┗ */(sprpap sprpap) {
      if (this.spr_u2593__u2517_/* $VF was: spr▓┗ */()) {
         throw new IllegalArgumentException(sprrpk.spr_u2156__u201C_/* $VF was: spr⅖“ */("C/t#u/cjw+s>b8ijd+i$h>'\"f<bjD%k%u\u001ef(k/)"));
      }

      this.spr_u2018_ = sprpap;
   }

   @sprtea
   public boolean spr_u2593__u2517_/* $VF was: spr▓┗ */() {
      return this.spr_u2020_ == 2;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 1;
      int l1 = 2 ^ 5;
      int i2 = (3 ^ 5) << 3 ^ 2;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @sprtea
   public void spr_u215B__u251A_/* $VF was: spr⅛┚ */(byte[] abyte) {
      this.spr_u201D_ = abyte;
   }

   @sprtea
   public sprbvo spr_u322B__u20E1__u251A_/* $VF was: spr㈫⃡┚ */() {
      return this.spr_u2026_;
   }

   @sprtea
   public void spr_u2533__u2517_/* $VF was: spr┳┗ */(sprsuo sprsuo) {
      if (this.spr_u2593__u2517_/* $VF was: spr▓┗ */()) {
         throw new IllegalArgumentException(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("@IwEvI`\ftMpXa^j\fgMjBkX$DeZa\fTE|ae\\*"));
      }

      this.spr_u2031_ = sprsuo;
   }

   @sprtea
   public void spr_u2532__u2509_/* $VF was: spr┲┉ */(sprwbp sprwbp) {
      if (!this.spr_u2593__u2517_/* $VF was: spr▓┗ */()) {
         throw new IllegalArgumentException(sprrpk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004h$'.b9n8b.':f>s/u$')f$i%sjo+q/')h&h8)"));
      }

      this.spr_u203C_ = sprwbp;
   }

   @sprtea
   public sprwbp spr_u224C__u00B6_/* $VF was: spr≌¶ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public sprpap spr_u25A4__u250A_/* $VF was: spr▤┊ */() {
      return this.spr_u2018_;
   }

   @sprtea
   public byte[] spr_u2595__u251A_/* $VF was: spr▕┚ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public sprsuo spr_u254B__u2517_/* $VF was: spr╋┗ */() {
      return this.spr_u2031_;
   }
}
