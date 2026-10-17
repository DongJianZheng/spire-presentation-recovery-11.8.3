package com.spire.presentation.packages;


import com.spire.presentation.packages.spramja;
import com.spire.presentation.packages.sprazia;
import com.spire.presentation.packages.sprbrz;
import com.spire.presentation.packages.sprcmp;
import com.spire.presentation.packages.sprfgja;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprliy;
import com.spire.presentation.packages.sprlzia;
import com.spire.presentation.packages.sprszca;
import com.spire.presentation.packages.sprujo;
import com.spire.presentation.packages.sprvgy;
public final class sproly extends sprliy {
   private int spr_u201C_;
   private String spr_u2018_;
   private static final int spr_u2020_ = 57005;
   private int spr_u2026_ = 65535;
   private String spr_u203C_;
   private static final int spr_u201D_ = 3;
   private byte[] spr_u2031_;

   public sproly() {
      this.spr_u203B__u258B_/* $VF was: spr※▋ */(null);
      this.spr_u251E__u2588_/* $VF was: spr┞█ */(null);
   }

   public long spr_u2540__u258A_/* $VF was: spr╀▊ */() {
      return this.spr_u2557__u2589_/* $VF was: spr╗▉ */() != null && this.spr_u2557__u2589_/* $VF was: spr╗▉ */().length() > 0 ? this.spr_u2557__u2589_/* $VF was: spr╗▉ */().length() * 2 : 0;
   }

   public long spr_u2553__u258A_/* $VF was: spr╓▊ */() {
      return this.spr_u2557__u2589_/* $VF was: spr╗▉ */() != null && this.spr_u2557__u2589_/* $VF was: spr╗▉ */().length() > 0 ? this.spr_u2557__u2589_/* $VF was: spr╗▉ */().length() * 2 + 6 : 0;
   }

   public int spr_u2042__u258B_/* $VF was: spr⁂▋ */() {
      return this.spr_u201C_;
   }

   @Override
   public long spr_u252F__u2013_/* $VF was: spr┯– */() {
      return 6L + (this.spr_u233C__u2589_/* $VF was: spr⌼▉ */() & 4294967295L) + 2L + 2L + 16L + 4L + 4L + (this.spr_u2553__u258A_/* $VF was: spr╓▊ */() & 4294967295L) > 0L
         ? this.spr_u2553__u258A_/* $VF was: spr╓▊ */() & 4294967295L
         : 0L;
   }

   @Override
   public void spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u2042__u258B_/* $VF was: spr⁂▋ */());
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u233C__u2589_/* $VF was: spr⌼▉ */());
      if ((this.spr_u233C__u2589_/* $VF was: spr⌼▉ */() & 4294967295L) > 1L) {
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(
            sprszca.spr_u2592__u2534_/* $VF was: spr▒┴ */()
               .spr_u2557__u2513_/* $VF was: spr╗┓ */(this.spr_u2120__u2588_/* $VF was: spr℠█ */().substring((this.spr_u2042__u258B_/* $VF was: spr⁂▋ */() & 65535) * 3))
         );
      }

      sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)0);
      sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u2589__u2589_/* $VF was: spr▉▉ */());
      sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(57005);
      byte[] abyte1 = new byte[16];
      boolean flag1 = true;
      abyte1[0] = 0;
      abyte1[1] = 0;
      abyte1[2] = 0;
      abyte1[3] = 0;
      abyte1[4] = 0;
      abyte1[5] = 0;
      abyte1[6] = 0;
      abyte1[7] = 0;
      abyte1[8] = 0;
      abyte1[9] = 0;
      abyte1[10] = 0;
      abyte1[11] = 0;
      abyte1[12] = 0;
      abyte1[13] = 0;
      abyte1[14] = 0;
      abyte1[15] = 0;
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte1);
      byte[] abyte = new byte[4];
      boolean flag = true;
      abyte[0] = 0;
      abyte[1] = 0;
      abyte[2] = 0;
      abyte[3] = 0;
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2553__u258A_/* $VF was: spr╓▊ */());
      if ((this.spr_u2553__u258A_/* $VF was: spr╓▊ */() & 4294967295L) > 0L) {
         sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2540__u258A_/* $VF was: spr╀▊ */());
         sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(3);
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2557__u2513_/* $VF was: spr╗┓ */(this.spr_u2557__u2589_/* $VF was: spr╗▉ */()));
      }
   }

   @Override
   public sprlzia spr_u257B__u2588_/* $VF was: spr╻█ */() {
      return sprvgy.spr_u2020_;
   }

   public void spr_u203B__u258B_(java.lang.String arg0) {
      if (!(arg0 == null)) {
         int recoveredValue0 = com.spire.presentation.packages.sproly.spr_u2592__u2588_((java.lang.String)(arg0));
         int recoveredValue1 = (recoveredValue0 & 65535);
         int recoveredValue2 = recoveredValue1;
         int recoveredValue3 = ((java.lang.String)(arg0)).length();
         int recoveredValue4 = (recoveredValue2 & 65535);
         int recoveredValue5 = (recoveredValue4 * 3);
         int recoveredValue6 = (recoveredValue3 - recoveredValue5);
         if (!(recoveredValue6 <= 32767)) {
            java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcmp.spr_u2156__u201C_((java.lang.String)(("\u0017h%o\u0006g\"nvj3h1r>&5g8!\"&4cvk9t3&\"n7hv5d1`1v.!o\"nvh#j:+\"c$k?h7r9tvo8e:s%o c\u007f("))))));
            throw recoveredValue10;
         }
         this.spr_u2586__u258A_((int)(recoveredValue2));
         ((com.spire.presentation.packages.sproly)(this)).spr_u2018_ = arg0;
         return;
      }
      this.spr_u2586__u258A_((int)(0));
      ((com.spire.presentation.packages.sproly)(this)).spr_u2018_ = null;
      return;
   }

   public String spr_u2120__u2588_/* $VF was: spr℠█ */() {
      return this.spr_u2018_;
   }

   public int spr_u2589__u2589_/* $VF was: spr▉▉ */() {
      return this.spr_u2026_;
   }

   public String spr_u2557__u2589_/* $VF was: spr╗▉ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u253B__u2589_/* $VF was: spr┻▉ */() {
      byte[] abyte = null;
      if (this.spr_u2031_ != null) {
         byte[] abyte1 = new byte[this.spr_u2031_.length];
         boolean flag = true;
         abyte = abyte1;
         System.arraycopy(this.spr_u2031_, 0, abyte, 0, this.spr_u2031_.length);
      }

      return abyte;
   }

   @Override
   public String spr_u2022__u2506_/* $VF was: spr•┆ */() {
      return this.spr_u2557__u2589_/* $VF was: spr╗▉ */();
   }

   public void spr_u2533__u2589_/* $VF was: spr┳▉ */(int i) {
      this.spr_u2026_ = i;
   }

   public long spr_u233C__u2589_/* $VF was: spr⌼▉ */() {
      return (this.spr_u2018_ != null ? this.spr_u2018_.length() - (this.spr_u2042__u258B_/* $VF was: spr⁂▋ */() & 65535) * 3 : 0) + 1;
   }

   @Override
   public void spr_u322B__u20E1__u2515_/* $VF was: spr㈫⃡┕ */(sprujo sprujo) throws Exception {
      int a = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
      long j = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L;
      StringBuilder stringbuilder = new StringBuilder();
      if ((j & 4294967295L) > 1L) {
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(
            stringbuilder, sprszca.spr_u2592__u2534_/* $VF was: spr▒┴ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */((int)(j & 4294967295L) - 1))
         );
         int ax = 0;

         for (int k1 = ax; k1 < (a & 65535); k1 = ax) {
            stringbuilder.insert(0, sprazia.spr_u201C_);
            ax++;
            stringbuilder.insert(0, sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0015"));
         }

         this.spr_u203B__u258B_/* $VF was: spr※▋ */(stringbuilder.toString());
      }

      sprujo.spr_u2501__u00A9_/* $VF was: spr━© */();
      this.spr_u2533__u2589_/* $VF was: spr┳▉ */(sprujo.spr_u201C__u2514_/* $VF was: spr“└ */());
      int j1 = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
      spramja.spr_u2528__u21A0__uFEFF__u2014_/* $VF was: spr┨↠﻿— */(j1 == 57005, sprcmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("p3t%o9h\u0018s;d3tvu>i#j2&4cvc's7j%&f~\u0012C\u0017B"));
      sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(16);
      sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(4);
      long ax = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L;
      if ((ax & 4294967295L) > 0L) {
         long axx = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L;
         spramja.spr_u2528__u21A0__uFEFF__u2014_/* $VF was: spr┨↠﻿— */(
            (sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535) == 3,
            sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u001fp\tB:Z\u0000N\t\u001b\u001fS\u0003N\u0000_LY\t\u001b\tJ\u0019Z\u0000HL\b")
         );
         this.spr_u251E__u2588_/* $VF was: spr┞█ */(
            sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2532__u2518_/* $VF was: spr┲┘ */(sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */((int)(axx & 4294967295L)))
         );
         if ((ax & 4294967295L) > (axx & 4294967295L) + 6L) {
            this.spr_u2031_ = sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */((int)(ax & 4294967295L) - 6 - (int)(axx & 4294967295L));
         }
      }
   }

   public void spr_u251E__u2588_/* $VF was: spr┞█ */(String s) {
      this.spr_u203C_ = s;
   }

   private /* synthetic */ void spr_u2586__u258A_(int value) {
        this.spr_u201C_ = value;
    }

   private static int spr_u2592__u2588_(java.lang.String arg0) {
      if (arg0 != null) {
         int recoveredValue0 = 0;
         int recoveredValue1 = (int)(recoveredValue0);
         java.lang.String recoveredValue2 = (java.lang.String)(arg0);
         looprecoveredValue3: while (true) {
            int recoveredValue4 = ((java.lang.String)(recoveredValue2)).length();
            int recoveredValue5 = (recoveredValue1 & 65535);
            int recoveredValue6 = (recoveredValue5 * 3);
            int recoveredValue7 = (recoveredValue6 + 3);
            if (recoveredValue4 <= recoveredValue7) {
               return (int)(recoveredValue1);
            } else {
               int recoveredValue8 = (recoveredValue1 & 65535);
               int recoveredValue9 = (recoveredValue8 * 3);
               char recoveredValue10 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue9));
               if (recoveredValue10 != 46) {
                  return (int)(recoveredValue1);
               } else {
                  int recoveredValue11 = (recoveredValue1 & 65535);
                  int recoveredValue12 = (recoveredValue11 * 3);
                  int recoveredValue13 = (recoveredValue12 + 1);
                  char recoveredValue14 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue13));
                  if (recoveredValue14 != 46) {
                     return (int)(recoveredValue1);
                  } else {
                     int recoveredValue15 = (recoveredValue1 & 65535);
                     int recoveredValue16 = (recoveredValue15 * 3);
                     int recoveredValue17 = (recoveredValue16 + 2);
                     char recoveredValue18 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue17));
                     if (recoveredValue18 == 92) {
                        int recoveredValue19 = recoveredValue1 + (1);
                        int recoveredValue20 = (int)(recoveredValue19);
                        java.lang.String recoveredValue21 = (java.lang.String)(arg0);
                        recoveredValue1 = recoveredValue20;
                        recoveredValue2 = recoveredValue21;
                        continue looprecoveredValue3;
                     } else {
                        int recoveredValue22 = (recoveredValue1 & 65535);
                        int recoveredValue23 = (recoveredValue22 * 3);
                        int recoveredValue24 = (recoveredValue23 + 2);
                        char recoveredValue25 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue24));
                        if (recoveredValue25 != 47) {
                           return (int)(recoveredValue1);
                        } else {
                           int recoveredValue26 = recoveredValue1 + (1);
                           int recoveredValue27 = (int)(recoveredValue26);
                           java.lang.String recoveredValue28 = (java.lang.String)(arg0);
                           recoveredValue1 = recoveredValue27;
                           recoveredValue2 = recoveredValue28;
                           continue looprecoveredValue3;
                        }
                     }
                  }
               }
            }
         }
      } else {
         return (int)(0);
      }
   }
}
