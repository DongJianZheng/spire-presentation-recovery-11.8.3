package com.spire.presentation.packages;

public abstract class sprovda {
   public int spr_u203C_;
   public Byte[] spr_u201D_;
   public sprnbea spr_u2031_;

   public Byte[] spr_u25CD__u2122_/* $VF was: spr◍™ */() {
      return this.spr_u201D_;
   }

   public sprovda(int i) {
this(new Byte[i], i);
   }

   public sprovda() {
   }

   public static String spr_u2580__u2122_/* $VF was: spr▀™ */(Byte[] abyte, int[] aint) {
      return sprbxda.spr_u2580__u2122_/* $VF was: spr▀™ */(abyte, aint);
   }

   public void spr_u2102__u215F_/* $VF was: sprℂ⅟ */(String s, int i, int j) {
      int k = i;

      int l;
      for (int i1 = l = 0; i1 < j; i1 = l) {
         Byte[] abyte = this.spr_u201D_;
         int j1 = this.spr_u203C_++;
         Byte obyte = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(s.charAt(k), 4);
         l++;
         abyte[j1] = obyte;
         k++;
      }
   }

   public void spr_u258F__u2122_/* $VF was: spr▏™ */(String s) {
      if (!sprbxda.spr_u2590__u2122_/* $VF was: spr▐™ */(s)) {
         throw new sprquha(sprkza.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u00163\u0019)\u0011!X\u00016\u0016X+\u0019(\u001d"));
      }

      if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         int i = s.length();
         int j = 0;
         int k = 0;
         int l;
         int i1 = l = 0;

         while (true) {
            if (i1 >= i) {
               i1 = k;
               break;
            }

            if (s.charAt(l) != '.') {
               k++;
            } else {
               if (l == 0) {
                  i1 = k;
                  break;
               }

               this.spr_u25A6__u2122_/* $VF was: spr▦™ */(s, j, k);
               j += k + 1;
               k = 0;
            }

            i1 = ++l;
         }

         if (i1 > 0) {
            this.spr_u25A6__u2122_/* $VF was: spr▦™ */(s, j, k);
         }
      }

      this.spr_u201D_[this.spr_u203C_++] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(0, 9);
   }

   public sprovda(Byte[] abyte, int i) {
      if (abyte == null) {
         throw new sprkyja(sprtci.spr_u2156__u201C_/* $VF was: spr⅖“ */("<O8\\;H"));
      }

      if (i <= 0) {
         throw new sprawja("length", sprkza.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\r6\fe\u001a X\"\n \u00191\u001d7X1\u0010$\u0016e\u0002 \n*V"));
      }

      this.spr_u201D_ = abyte;
      this.spr_u203C_ = i;
      this.spr_u2031_ = new sprnbea(new sprrxja<>(this.spr_u201D_, 0, 12));
   }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u203C_;
   }

   public sprnbea spr_u2530__u2122_/* $VF was: spr┰™ */() {
      return this.spr_u2031_;
   }

   public int spr_uFE34__u2122_/* $VF was: spr︴™ */(int[] aint) {
      return (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_[aint[0]++], 6) << 24)
         + (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_[aint[0]++], 6) << 16)
         + (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_[aint[0]++], 6) << 8)
         + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_[aint[0]++], 6);
   }

   public void spr_u251B__u2517_/* $VF was: spr┛┗ */(int i) {
      this.spr_u201D_[this.spr_u203C_++] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */((spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(i, 8) & 0xFF00) >> 8, 9);
      this.spr_u201D_[this.spr_u203C_++] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(i, 8) & 0xFF, 9);
   }

   public String spr_u322C__u20DD__u215F_/* $VF was: spr㈬⃝⅟ */(int[] aint) {
      return sprbxda.spr_u2580__u2122_/* $VF was: spr▀™ */(this.spr_u201D_, aint);
   }

   public void spr_u25A6__u2122_/* $VF was: spr▦™ */(String s, int i, int j) {
      this.spr_u201D_[this.spr_u203C_++] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(j, 9);
      this.spr_u2102__u215F_/* $VF was: sprℂ⅟ */(s, i, j);
   }

   public int spr_u224C__u2122_/* $VF was: spr≌™ */(int[] aint) {
      return spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(
         (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_[aint[0]++], 6) << 8) + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_[aint[0]++], 6), 9
      );
   }
}
