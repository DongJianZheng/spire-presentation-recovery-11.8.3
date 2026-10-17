package com.spire.presentation.packages;

public class sprcjha extends sprszca {
   private boolean spr_u2020_;
   public static final int spr_u2026_ = 12000;
   public static final int spr_u201D_ = 12001;
   private boolean spr_u2031_;

   public sprcjha(boolean i, boolean j, boolean k) {
      super(i ? 12001 : 12000);
      this.spr_u2031_ = (boolean)i;
      this.spr_u2020_ = (boolean)j;
      boolean flag;
      if (k) {
         flag = (boolean)i;
         this.spr_u2556__u215C_/* $VF was: spr╖⅜ */(sprwko.spr_u00AC__u2516_/* $VF was: spr¬┖ */(), sprukha.spr_u00AC__u2516_/* $VF was: spr¬┖ */());
      } else {
         this.spr_u2556__u215C_/* $VF was: spr╖⅜ */(new sprerha(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("￮")), new sprzaia(sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("ﾷ")));
         flag = (boolean)i;
      }

      sprcjha sprcjha;
      if (flag) {
         sprcjha = this;
         this.spr_u00A7_ = "utf-32BE";
         super.spr_u2026_ = "UTF-32 (Big-Endian)";
         this.spr_u224B_ = "utf-32BE";
         this.spr_uFE34_ = "utf-32BE";
      } else {
         sprcjha = this;
         this.spr_u00A7_ = "utf-32";
         super.spr_u2026_ = "Unicode (UTF-32)";
         this.spr_u224B_ = "utf-32";
         this.spr_uFE34_ = "utf-32";
      }

      sprcjha.spr_u2042_ = 12000;
   }

   @Override
   public int spr_u2018__u215C_/* $VF was: spr‘⅜ */(char[] achar, int i, int j) {
      if (achar == null) {
         throw new sprkyja(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("puro`"));
      }

      if (i >= 0 && i <= achar.length) {
         if (j >= 0 && j <= achar.length - i) {
            return new sprttca(this.spr_u2031_, this.spr_uFE3B__u215C_/* $VF was: spr︻⅜ */()).spr_u253E__u2018_/* $VF was: spr┾‘ */(achar, i, j);
         } else {
            throw new sprawja("count", spr_u252D__u215C_/* $VF was: spr┭⅜ */(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\azA|}zvBRoa|j")));
         }
      } else {
         throw new sprawja("index", spr_u252D__u215C_/* $VF was: spr┭⅜ */(sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */(".8\b\u0018\u000e$\b/0\u000b\u001d8\u000e3")));
      }
   }

   @Override
   public boolean equals(Object object) {
      sprcjha sprcjha = object instanceof sprcjha ? (sprcjha)object : null;
      return sprcjha != null && this.spr_u203C_ == sprcjha.spr_u203C_ && this.spr_u2031_ == sprcjha.spr_u2031_ && this.spr_u2020_ == sprcjha.spr_u2020_ && super.equals(object);
   }

   @Override
   public byte[] spr_u2529__u215B_/* $VF was: spr┩⅛ */() {
      if (this.spr_u2020_) {
         byte[] abyte1 = new byte[4];
         boolean flag = true;
         byte[] abyte = abyte1;
         if (this.spr_u2031_) {
            abyte[2] = -2;
            abyte[3] = -1;
            return abyte;
         } else {
            abyte[0] = -1;
            abyte[1] = -2;
            return abyte;
         }
      } else {
         byte[] abyte2 = new byte[0];
         boolean flag1 = true;
         return abyte2;
      }
   }

   @Override
   public int hashCode() {
      int i = super.hashCode();
      if (this.spr_u2031_) {
         i ^= 31;
      }

      if (this.spr_u2020_) {
         i ^= 63;
      }

      return i;
   }

   @Override
   public int spr_u2503__u2018_/* $VF was: spr┃‘ */(int i) {
      if (i < 0) {
         throw new sprawja(sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0016>\n\t\u0000?\u0001>"), sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("]r}0}xt|gtex3sfpqxa=axbhzovy="));
      } else {
         return i / 2 + 2;
      }
   }

   public sprcjha(boolean i, boolean j) {
      this((boolean)i, (boolean)j, false);
   }

   @Override
   public int spr_u21A1__u215B_/* $VF was: spr↡⅛ */(int i) {
      if (i < 0) {
         throw new sprawja(
            sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0007+\u001d\t\u0000?\u0001>"), sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("]r}0}xt|gtex3sfpqxa=axbhzovy=")
         );
      } else {
         return (i + 1) * 4;
      }
   }

   @Override
   public sprhzca spr_u25A1__u215B_/* $VF was: spr□⅛ */() {
      return new sprbfha(this.spr_u2031_, this.spr_uFE3B__u215C_/* $VF was: spr︻⅜ */(), null);
   }

   @Override
   public int spr_u2555__u215C_/* $VF was: spr╕⅜ */(char[] achar, int i, int j, byte[] abyte, int k) {
      int l = abyte.length - k;
      int i1 = this.spr_u2018__u215C_/* $VF was: spr‘⅜ */(achar, i, j);
      if (l < i1) {
         throw new sprquha(spr_u252D__u215C_/* $VF was: spr┭⅜ */(sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u001d-0\u0003\u00019\u001a,\t#\f#\n$\u001b\u0019\u001f+\f/")));
      }

      new sprttca(this.spr_u2031_, this.spr_uFE3B__u215C_/* $VF was: spr︻⅜ */()).spr_u232B__u2019_/* $VF was: spr⌫’ */(achar, i, j, abyte, k);
      return i1;
   }

   @Override
   public int spr_u2157__u215B_/* $VF was: spr⅗⅛ */(byte[] abyte, int i, int j, char[] achar, int k) {
      return new sprueda(this.spr_u2031_, this.spr_u252A__u215C_/* $VF was: spr┪⅜ */()).spr_u2476__u2018_/* $VF was: spr⑶‘ */(abyte, i, j, achar, k);
   }

   @Override
   public int spr_u2509__u2019_/* $VF was: spr┉’ */(byte[] abyte, int i, int j) {
      return new sprueda(this.spr_u2031_, this.spr_u252A__u215C_/* $VF was: spr┪⅜ */()).spr_u2509__u2019_/* $VF was: spr┉’ */(abyte, i, j);
   }

   public sprcjha() {
      this(false, true, false);
   }

   @Override
   public sprndda spr_u25A9__u215B_/* $VF was: spr▩⅛ */() {
      return new sprfiha(this.spr_u2031_, this.spr_u252A__u215C_/* $VF was: spr┪⅜ */());
   }
}
