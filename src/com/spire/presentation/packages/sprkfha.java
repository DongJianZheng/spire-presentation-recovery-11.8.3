package com.spire.presentation.packages;

@sprrsa
public class sprkfha extends sprszca {
   public static final int spr_u201D_ = 65001;
   private boolean spr_u2031_;

   @Override
   public sprndda spr_u25A9__u215B_/* $VF was: spr▩⅛ */() {
      return new sprlnha(this.spr_u252A__u215C_/* $VF was: spr┪⅜ */());
   }

   @Override
   public int spr_u2018__u215C_/* $VF was: spr‘⅜ */(char[] achar, int i, int j) {
      return new sprnwca(this.spr_uFE3B__u215C_/* $VF was: spr︻⅜ */()).spr_u253E__u2018_/* $VF was: spr┾‘ */(achar, i, j);
   }

   @Override
   public int spr_u21A1__u215B_/* $VF was: spr↡⅛ */(int i) {
      if (i < 0) {
         throw new sprawja(
            spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u001bh\u0001J\u001c|\u001d}"), sprrcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Aia+achg{oyc/hzkmc}&}c~sftjb!")
         );
      } else {
         return (i + 1) * 3;
      }
   }

   public sprkfha(boolean i) {
      this((boolean)i, false);
   }

   @Override
   public sprhzca spr_u25A1__u215B_/* $VF was: spr□⅛ */() {
      return new sprnoha(this.spr_uFE3B__u215C_/* $VF was: spr︻⅜ */(), null);
   }

   public sprkfha(boolean i, boolean j) {
      super(65001);
      this.spr_u2031_ = (boolean)i;
      sprkfha sprkfha;
      if (j) {
         sprkfha = this;
         this.spr_u2556__u215C_/* $VF was: spr╖⅜ */(sprwko.spr_u00AC__u2516_/* $VF was: spr¬┖ */(), sprukha.spr_u00AC__u2516_/* $VF was: spr¬┖ */());
      } else {
         sprkfha = this;
         this.spr_u2556__u215C_/* $VF was: spr╖⅜ */(sprwko.spr_u215B__u2519_/* $VF was: spr⅛┙ */(), sprukha.spr_u215B__u2519_/* $VF was: spr⅛┙ */());
      }

      sprkfha.spr_uFE34_ = this.spr_u00A7_ = this.spr_u224B_ = "utf-8";
      this.spr_u2026_ = "Unicode (UTF-8)";
      this.spr_u232B_ = true;
      this.spr_uFE3C_ = true;
      this.spr_uFEFF__u2014_ = true;
      this.spr_u2030_ = true;
      this.spr_u2042_ = 1200;
   }

   @Override
   public int spr_u2157__u215B_/* $VF was: spr⅗⅛ */(byte[] abyte, int i, int j, char[] achar, int k) {
      return new sprlcda(this.spr_u252A__u215C_/* $VF was: spr┪⅜ */()).spr_u2476__u2018_/* $VF was: spr⑶‘ */(abyte, i, j, achar, k);
   }

   @Override
   public int spr_u2509__u2019_/* $VF was: spr┉’ */(byte[] abyte, int i, int j) {
      return new sprlcda(this.spr_u252A__u215C_/* $VF was: spr┪⅜ */()).spr_u2509__u2019_/* $VF was: spr┉’ */(abyte, i, j);
   }

   @Override
   public int hashCode() {
      return super.hashCode();
   }

   public sprkfha() {
      this(false, false);
   }

   @Override
   public int spr_u2555__u215C_/* $VF was: spr╕⅜ */(char[] achar, int i, int j, byte[] abyte, int k) {
      return new sprnwca(this.spr_uFE3B__u215C_/* $VF was: spr︻⅜ */()).spr_u232B__u2019_/* $VF was: spr⌫’ */(achar, i, j, abyte, k);
   }

   @Override
   public byte[] spr_u2529__u215B_/* $VF was: spr┩⅛ */() {
      if (this.spr_u2031_) {
         byte[] abyte = new byte[3];
         boolean flag = true;
         abyte[0] = -17;
         abyte[1] = -69;
         abyte[2] = -65;
         return abyte;
      } else {
         byte[] abyte1 = new byte[0];
         boolean flag1 = true;
         return abyte1;
      }
   }

   @Override
   public int spr_u2503__u2018_/* $VF was: spr┃‘ */(int i) {
      if (i < 0) {
         throw new sprawja(spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\n}\u0016J\u001c|\u001d}"), sprrcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Aia+achg{oyc/hzkmc}&}c~sftjb!"));
      } else {
         return i + 1;
      }
   }

   @Override
   public boolean equals(Object object) {
      sprkfha sprkfha = object instanceof sprkfha ? (sprkfha)object : null;
      return sprkfha != null
         && this.spr_u203C_ == sprkfha.spr_u203C_
         && this.spr_u2031_ == sprkfha.spr_u2031_
         && this.spr_u252A__u215C_/* $VF was: spr┪⅜ */().equals(sprkfha.spr_u252A__u215C_/* $VF was: spr┪⅜ */())
         && this.spr_uFE3B__u215C_/* $VF was: spr︻⅜ */().equals(sprkfha.spr_uFE3B__u215C_/* $VF was: spr︻⅜ */());
   }
}
