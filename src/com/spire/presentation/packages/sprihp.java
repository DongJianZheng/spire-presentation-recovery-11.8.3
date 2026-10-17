package com.spire.presentation.packages;

@sprtea
public class sprihp {
   @sprtea
   public boolean spr_uFE3B_;
   @sprtea
   public long spr_u203B_;
   @sprtea
   public long spr_u00A7_;
   @sprtea
   public long spr_u2046_;
   @sprtea
   public long spr_u2122_;
   @sprtea
   public sprlzia spr_u2021_;
   @sprtea
   public static final int spr_u2022_ = 128;
   @sprtea
   public int spr_u00AE_;
   @sprtea
   public long spr_u00A9_;
   @sprtea
   public String spr_u2019_;
   private static final int spr_u00B6_ = 64;
   @sprtea
   public int spr_u201C_;
   @sprtea
   public long spr_u2018_;
   private static final int spr_u2020_ = 20;
   @sprtea
   public static final long spr_u2026_ = 4294967295L;
   private static final int spr_u203C_ = 16;
   @sprtea
   public long spr_u201D_;
   @sprtea
   public long spr_u2031_;

   @sprtea
   public sprihp(String s, boolean i, sprlzia sprlzia) {
      this();
      this.spr_u2019_ = s;
      this.spr_u00AE_ = i ? 5 : 1;
      this.spr_u2021_ = sprlzia;
      this.spr_u2122_ = i ? 4294967295L : 0L;
   }

   @sprtea
   public void spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) {
      byte[] abyte2 = new byte[64];
      boolean flag = true;
      byte[] abyte = abyte2;
      int i;
      sprfgja sprfgjax;
      if (sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(this.spr_u2019_)) {
         byte[] abyte1;
         if ((abyte1 = sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2557__u2513_/* $VF was: spr╗┓ */(this.spr_u2019_)).length > 62) {
            String s = sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "4j\u0005\"\u000ec\rg@%\u001b2\u001d%@k\u0013\"\u0014m\u000f\"\fm\u000ee@d\u000fp@u\u0012k\u0014k\u000ee@v\u000f\"\u0013v\u0012w\u0003v\u0015p\u0005f@q\u0014m\u0012c\u0007gN"
            );
            Object[] aobject = new Object[1];
            boolean flag1 = true;
            aobject[0] = this.spr_u2019_;
            throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         System.arraycopy(abyte1, 0, abyte, 0, abyte1.length);
         i = abyte1.length + 2;
         sprfgjax = sprfgja;
      } else {
         i = 0;
         sprfgjax = sprfgja;
      }

      sprfgjax.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte);
      sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(i);
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)this.spr_u00AE_);
      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)this.spr_u201C_);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2031_ & 4294967295L);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2046_ & 4294967295L);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u201D_ & 4294967295L);
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2021_.spr_u21C7_/* $VF was: spr⇇ */());
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u00A9_ & 4294967295L);
      sprfgja.spr_u2580__u2517_/* $VF was: spr▀┗ */(this.spr_u00A7_);
      sprfgja.spr_u2580__u2517_/* $VF was: spr▀┗ */(this.spr_u203B_);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2122_ & 4294967295L);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2018_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(0);
   }

   @sprtea
   public sprihp(String s, int i, long j) {
      this();
      this.spr_u2019_ = s;
      this.spr_u00AE_ = i;
      this.spr_u2018_ = j;
      this.spr_u2122_ = 4294967295L;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 5;
      int k1 = 4 << 4 ^ (2 ^ 5) << 1;
      int l1 = (3 ^ 5) << 3 ^ 4;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   @sprtea
   public sprihp() {
      this.spr_u00AE_ = 0;
      this.spr_u201C_ = 1;
      this.spr_u2031_ = 4294967295L;
      this.spr_u2046_ = 4294967295L;
      this.spr_u201D_ = 4294967295L;
      this.spr_u2021_ = sprlzia.spr_u2026_;
   }

   @sprtea
   public sprihp(sprujo sprujo) {
      int i = (int)sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      byte[] abyte;
      if ((abyte = sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(64)).length >= 64) {
         int j;
         if ((j = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535) <= 64) {
            sprihp sprihp;
            if (j > 0) {
               if (j > abyte.length) {
                  throw new IllegalStateException(sprazaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006;7s!' &1''!77r &< 256r 76? r'=s06r0=! &\"'|"));
               }

               sprihp = this;
               this.spr_u2019_ = sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, 0, j - 2);
            } else {
               sprihp = this;
               this.spr_u2019_ = null;
            }

            sprihp.spr_u00AE_ = sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255;
            if (this.spr_u00AE_ == 0) {
               sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(i + 128);
            } else {
               this.spr_u201C_ = sprujo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255;
               this.spr_u2031_ = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
               this.spr_u2046_ = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
               this.spr_u201D_ = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
               this.spr_u2021_ = new sprlzia(sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(16));
               this.spr_u00A9_ = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
               this.spr_u00A7_ = sprujo.spr_u2019__u2518_/* $VF was: spr’┘ */();
               if (sprmvo.spr_u2159__u2516_/* $VF was: spr⅙┖ */(sprujo, 20)) {
                  this.spr_u203B_ = sprujo.spr_u2019__u2518_/* $VF was: spr’┘ */();
                  this.spr_u2122_ = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
                  this.spr_u2018_ = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L;
                  sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
               }
            }
         }
      }
   }
}
