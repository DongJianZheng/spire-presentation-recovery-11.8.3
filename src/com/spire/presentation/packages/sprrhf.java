package com.spire.presentation.packages;

import com.spire.presentation.SaveToImageOption;

public class sprrhf {
   private int spr_u2021_;
   private byte[] spr_u2022_;
   private int spr_u00AE_;
   private int spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   private byte[] spr_u201C_;
   private byte[] spr_u2018_;
   private int spr_u2020_;
   private spraze spr_u2026_;
   public byte[] spr_u203C_;
   private sprgf spr_u201D_;
   private int spr_u2031_;

   

   public byte[] spr_u25A4__u2042_/* $VF was: spr▤⁂ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2018_);
   }

   

   public byte[][] spr_u2013__u203B_/* $VF was: spr–※ */() {
      byte[][] abyte1 = new byte[4][];
      boolean flag = true;
      byte[][] abyte = abyte1;
      abyte[0] = this.spr_u203C_;
      abyte[1] = this.spr_u2022_;
      abyte[2] = this.spr_u201C_;
      abyte[3] = this.spr_u2018_;
      return abyte;
   }

   public void spr_u2546__u203B_/* $VF was: spr╆※ */(byte[] abyte) {
      this.spr_u00AE_ = 0;
      this.spr_u2019_ = 0;
      byte[] abyte2 = new byte[this.spr_u00A9_];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, 0, abyte1, 0, this.spr_u2022_.length);
      this.spr_u2022_ = this.spr_u2026_.spr_u250A__u203B_/* $VF was: spr┊※ */(abyte1);
   }

   public com.spire.presentation.packages.sprrhf spr_u2553__u2042_() {
      com.spire.presentation.packages.sprrhf recoveredValue1 = new com.spire.presentation.packages.sprrhf((com.spire.presentation.packages.sprrhf)(this));
      recoveredValue1.spr_u222C__u203B_();
      return (com.spire.presentation.packages.sprrhf)(recoveredValue1);
   }

   @Override
   public String toString() {
      String s = "";

      int i;
      for (int l = i = 0; l < 4; l = i) {
         StringBuilder stringbuilder = new StringBuilder().insert(0, s).append(this.spr_u244A__u2042_/* $VF was: spr⑊⁂ */()[i]);
         i++;
         s = stringbuilder.append(" ").toString();
      }

      s = new StringBuilder().insert(0, s).append(" ").append(this.spr_u00A9_).append(" ").append(this.spr_u2031_).append(" ").append(this.spr_u00B6_).append(" ").toString();
      byte[][] abyte = this.spr_u2013__u203B_/* $VF was: spr–※ */();

      int j;
      for (int k = j = 0; k < 4; k = ++j) {
         if (abyte[j] != null) {
            s = new StringBuilder().insert(0, s).append(new String(sprfqe.spr_u251C__u201D_/* $VF was: spr├” */(abyte[j]))).append(" ").toString();
         } else {
            s = new StringBuilder().insert(0, s).append(SaveToImageOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0012e\u000b)")).toString();
         }
      }

      return s;
   }

   public int[] spr_u244A__u2042_/* $VF was: spr⑊⁂ */() {
      int[] aint1 = new int[4];
      boolean flag = true;
      int[] aint = aint1;
      aint[0] = this.spr_u00AE_;
      aint[1] = this.spr_u2019_;
      aint[2] = this.spr_u2021_;
      aint[3] = this.spr_u2020_;
      return aint;
   }

   

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 3;
      int l1 = 5 << 3 ^ 4;
      int i2 = 5 << 4 ^ 2 << 1;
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

   private int spr_u2539__u203B_(int arg0) {
      int var2 = 1;

      int var3;
      for(int var10000 = var3 = 2; var10000 < arg0; var10000 = var3) {
         ++var2;
         var3 <<= 1;
      }

      return var2;
   }

   private void spr_u222C__u203B_() {
      com.spire.presentation.packages.sprgf recoveredValue0 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u201D_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprgf)(recoveredValue0)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue2 = new byte[recoveredValue1];
      byte[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2021_;
         int recoveredValue9 = (recoveredValue8 + 10000);
         if (recoveredValue6 >= recoveredValue9) {
            java.lang.IllegalStateException recoveredValue27 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwsga.spr_u2156__u201C_((java.lang.String)((":0.<#;o* ~:.+?;;\u0003;.8o7!~<**.<do"))))))))).append((int)((((com.spire.presentation.packages.sprrhf)(this)).spr_u2021_)))))).append((java.lang.String)((" ")))))).append((int)((((com.spire.presentation.packages.sprrhf)(this)).spr_u00AE_)))))).append((java.lang.String)((" ")))))).append((int)((((com.spire.presentation.packages.sprrhf)(this)).spr_u2019_)))))).toString())));
            throw recoveredValue27;
         } else {
            int recoveredValue28 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00AE_;
            int recoveredValue29 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2031_;
            if (recoveredValue28 != recoveredValue29) {
               int recoveredValue30 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00AE_;
               if (recoveredValue30 == 0) {
                  int recoveredValue31 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00AE_;
                  int recoveredValue32 = (recoveredValue31 + 1);
                  ((com.spire.presentation.packages.sprrhf)(this)).spr_u00AE_ = recoveredValue32;
                  ((com.spire.presentation.packages.sprrhf)(this)).spr_u2019_ = 0;
                  com.spire.presentation.packages.spraze recoveredValue33 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2026_;
                  byte[] recoveredValue34 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2022_;
                  byte[] recoveredValue35 = ((com.spire.presentation.packages.spraze)(recoveredValue33)).spr_u250A__u203B_((byte[])(recoveredValue34));
                  ((com.spire.presentation.packages.sprrhf)(this)).spr_u203C_ = recoveredValue35;
                  int recoveredValue36 = recoveredValue5 + (1);
                  int recoveredValue37 = (int)(recoveredValue36);
                  int recoveredValue38 = (int)(recoveredValue36);
                  recoveredValue5 = recoveredValue37;
                  recoveredValue6 = recoveredValue38;
                  continue looprecoveredValue7;
               } else {
                  int recoveredValue39 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2019_;
                  int recoveredValue40 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00B6_;
                  int recoveredValue41 = (recoveredValue40 - 1);
                  if (recoveredValue39 != recoveredValue41) {
                     com.spire.presentation.packages.sprgf recoveredValue42 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u201D_;
                     byte[] recoveredValue43 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u203C_;
                     byte[] recoveredValue44 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u203C_;
                     int recoveredValue45 = recoveredValue44.length;
                     ((com.spire.presentation.packages.sprgf)(recoveredValue42)).spr_u2449_((byte[])(recoveredValue43), (int)(0), (int)(recoveredValue45));
                     ((com.spire.presentation.packages.sprrhf)(this)).spr_u203C_ = recoveredValue3;
                     com.spire.presentation.packages.sprgf recoveredValue46 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u201D_;
                     byte[] recoveredValue47 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u203C_;
                     int recoveredValue48 = ((com.spire.presentation.packages.sprgf)(recoveredValue46)).spr_u257E_((byte[])(recoveredValue47), (int)(0));
                     int recoveredValue49 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2019_;
                     int recoveredValue50 = (recoveredValue49 + 1);
                     ((com.spire.presentation.packages.sprrhf)(this)).spr_u2019_ = recoveredValue50;
                     int recoveredValue51 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2019_;
                     int recoveredValue52 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00B6_;
                     int recoveredValue53 = (recoveredValue52 - 1);
                     if (recoveredValue51 != recoveredValue53) {
                        int recoveredValue54 = recoveredValue5 + (1);
                        int recoveredValue55 = (int)(recoveredValue54);
                        int recoveredValue56 = (int)(recoveredValue54);
                        recoveredValue5 = recoveredValue55;
                        recoveredValue6 = recoveredValue56;
                        continue looprecoveredValue7;
                     } else {
                        byte[] recoveredValue57 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u203C_;
                        byte[] recoveredValue58 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u201C_;
                        int recoveredValue59 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00A9_;
                        int recoveredValue60 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00AE_;
                        int recoveredValue61 = (recoveredValue60 - 1);
                        int recoveredValue62 = (recoveredValue59 * recoveredValue61);
                        int recoveredValue63 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00A9_;
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue57), (int)(0), (java.lang.Object)(recoveredValue58), (int)(recoveredValue62), (int)(recoveredValue63));
                        int recoveredValue64 = recoveredValue5 + (1);
                        int recoveredValue65 = (int)(recoveredValue64);
                        int recoveredValue66 = (int)(recoveredValue64);
                        recoveredValue5 = recoveredValue65;
                        recoveredValue6 = recoveredValue66;
                        continue looprecoveredValue7;
                     }
                  } else {
                     int recoveredValue67 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00AE_;
                     int recoveredValue68 = (recoveredValue67 + 1);
                     ((com.spire.presentation.packages.sprrhf)(this)).spr_u00AE_ = recoveredValue68;
                     ((com.spire.presentation.packages.sprrhf)(this)).spr_u2019_ = 0;
                     com.spire.presentation.packages.spraze recoveredValue69 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2026_;
                     byte[] recoveredValue70 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2022_;
                     byte[] recoveredValue71 = ((com.spire.presentation.packages.spraze)(recoveredValue69)).spr_u250A__u203B_((byte[])(recoveredValue70));
                     ((com.spire.presentation.packages.sprrhf)(this)).spr_u203C_ = recoveredValue71;
                     int recoveredValue72 = recoveredValue5 + (1);
                     int recoveredValue73 = (int)(recoveredValue72);
                     int recoveredValue74 = (int)(recoveredValue72);
                     recoveredValue5 = recoveredValue73;
                     recoveredValue6 = recoveredValue74;
                     continue looprecoveredValue7;
                  }
               }
            } else {
               int recoveredValue75 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2019_;
               int recoveredValue76 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00B6_;
               int recoveredValue77 = (recoveredValue76 - 1);
               if (!(recoveredValue75 != recoveredValue77)) {
                  com.spire.presentation.packages.sprgf recoveredValue78 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u201D_;
                  byte[] recoveredValue79 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u201C_;
                  byte[] recoveredValue80 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u201C_;
                  int recoveredValue81 = recoveredValue80.length;
                  ((com.spire.presentation.packages.sprgf)(recoveredValue78)).spr_u2449_((byte[])(recoveredValue79), (int)(0), (int)(recoveredValue81));
                  com.spire.presentation.packages.sprgf recoveredValue82 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u201D_;
                  int recoveredValue83 = ((com.spire.presentation.packages.sprgf)(recoveredValue82)).spr_u2522__uFEFF__u2014_();
                  byte[] recoveredValue84 = new byte[recoveredValue83];
                  ((com.spire.presentation.packages.sprrhf)(this)).spr_u2018_ = recoveredValue84;
                  com.spire.presentation.packages.sprgf recoveredValue85 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u201D_;
                  byte[] recoveredValue86 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2018_;
                  int recoveredValue87 = ((com.spire.presentation.packages.sprgf)(recoveredValue85)).spr_u257E_((byte[])(recoveredValue86), (int)(0));
                  return;
               }
               int recoveredValue88 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00AE_;
               if (recoveredValue88 == 0) {
                  int recoveredValue89 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00AE_;
                  int recoveredValue90 = (recoveredValue89 + 1);
                  ((com.spire.presentation.packages.sprrhf)(this)).spr_u00AE_ = recoveredValue90;
                  ((com.spire.presentation.packages.sprrhf)(this)).spr_u2019_ = 0;
                  com.spire.presentation.packages.spraze recoveredValue91 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2026_;
                  byte[] recoveredValue92 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2022_;
                  byte[] recoveredValue93 = ((com.spire.presentation.packages.spraze)(recoveredValue91)).spr_u250A__u203B_((byte[])(recoveredValue92));
                  ((com.spire.presentation.packages.sprrhf)(this)).spr_u203C_ = recoveredValue93;
                  int recoveredValue94 = recoveredValue5 + (1);
                  int recoveredValue95 = (int)(recoveredValue94);
                  int recoveredValue96 = (int)(recoveredValue94);
                  recoveredValue5 = recoveredValue95;
                  recoveredValue6 = recoveredValue96;
                  continue looprecoveredValue7;
               } else {
                  int recoveredValue97 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2019_;
                  int recoveredValue98 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00B6_;
                  int recoveredValue99 = (recoveredValue98 - 1);
                  if (recoveredValue97 != recoveredValue99) {
                     com.spire.presentation.packages.sprgf recoveredValue100 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u201D_;
                     byte[] recoveredValue101 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u203C_;
                     byte[] recoveredValue102 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u203C_;
                     int recoveredValue103 = recoveredValue102.length;
                     ((com.spire.presentation.packages.sprgf)(recoveredValue100)).spr_u2449_((byte[])(recoveredValue101), (int)(0), (int)(recoveredValue103));
                     ((com.spire.presentation.packages.sprrhf)(this)).spr_u203C_ = recoveredValue3;
                     com.spire.presentation.packages.sprgf recoveredValue104 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u201D_;
                     byte[] recoveredValue105 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u203C_;
                     int recoveredValue106 = ((com.spire.presentation.packages.sprgf)(recoveredValue104)).spr_u257E_((byte[])(recoveredValue105), (int)(0));
                     int recoveredValue107 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2019_;
                     int recoveredValue108 = (recoveredValue107 + 1);
                     ((com.spire.presentation.packages.sprrhf)(this)).spr_u2019_ = recoveredValue108;
                     int recoveredValue109 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2019_;
                     int recoveredValue110 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00B6_;
                     int recoveredValue111 = (recoveredValue110 - 1);
                     if (recoveredValue109 != recoveredValue111) {
                        int recoveredValue112 = recoveredValue5 + (1);
                        int recoveredValue113 = (int)(recoveredValue112);
                        int recoveredValue114 = (int)(recoveredValue112);
                        recoveredValue5 = recoveredValue113;
                        recoveredValue6 = recoveredValue114;
                        continue looprecoveredValue7;
                     } else {
                        byte[] recoveredValue115 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u203C_;
                        byte[] recoveredValue116 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u201C_;
                        int recoveredValue117 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00A9_;
                        int recoveredValue118 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00AE_;
                        int recoveredValue119 = (recoveredValue118 - 1);
                        int recoveredValue120 = (recoveredValue117 * recoveredValue119);
                        int recoveredValue121 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00A9_;
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue115), (int)(0), (java.lang.Object)(recoveredValue116), (int)(recoveredValue120), (int)(recoveredValue121));
                        int recoveredValue122 = recoveredValue5 + (1);
                        int recoveredValue123 = (int)(recoveredValue122);
                        int recoveredValue124 = (int)(recoveredValue122);
                        recoveredValue5 = recoveredValue123;
                        recoveredValue6 = recoveredValue124;
                        continue looprecoveredValue7;
                     }
                  } else {
                     int recoveredValue125 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00AE_;
                     int recoveredValue126 = (recoveredValue125 + 1);
                     ((com.spire.presentation.packages.sprrhf)(this)).spr_u00AE_ = recoveredValue126;
                     ((com.spire.presentation.packages.sprrhf)(this)).spr_u2019_ = 0;
                     com.spire.presentation.packages.spraze recoveredValue127 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2026_;
                     byte[] recoveredValue128 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2022_;
                     byte[] recoveredValue129 = ((com.spire.presentation.packages.spraze)(recoveredValue127)).spr_u250A__u203B_((byte[])(recoveredValue128));
                     ((com.spire.presentation.packages.sprrhf)(this)).spr_u203C_ = recoveredValue129;
                     int recoveredValue130 = recoveredValue5 + (1);
                     int recoveredValue131 = (int)(recoveredValue130);
                     int recoveredValue132 = (int)(recoveredValue130);
                     recoveredValue5 = recoveredValue131;
                     recoveredValue6 = recoveredValue132;
                     continue looprecoveredValue7;
                  }
               }
            }
         }
      }
   }


   public sprrhf(com.spire.presentation.packages.sprgf arg0, int arg1, int arg2, byte[] arg3) {
      super();
      this.spr_u2020_ = arg1;
      this.spr_u201D_ = arg0;
      com.spire.presentation.packages.spraze recoveredValue2 = new com.spire.presentation.packages.spraze((com.spire.presentation.packages.sprgf)((((com.spire.presentation.packages.sprrhf)(this)).spr_u201D_)));
      this.spr_u2026_ = recoveredValue2;
      com.spire.presentation.packages.sprgf recoveredValue3 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u201D_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprgf)(recoveredValue3)).spr_u2522__uFEFF__u2014_();
      this.spr_u00A9_ = recoveredValue4;
      int recoveredValue5 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00A9_;
      int recoveredValue6 = (recoveredValue5 << 3);
      double recoveredValue7 = (double)(recoveredValue6);
      double recoveredValue8 = (double)(arg1);
      double recoveredValue9 = (recoveredValue7 / recoveredValue8);
      double recoveredValue10 = java.lang.Math.ceil((double)(recoveredValue9));
      int recoveredValue11 = (int)(recoveredValue10);
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = (recoveredValue11 << arg1);
      int recoveredValue14 = (recoveredValue13 + 1);
      int recoveredValue15 = this.spr_u2539__u203B_((int)(recoveredValue14));
      int recoveredValue16 = recoveredValue15;
      double recoveredValue17 = (double)(recoveredValue16);
      double recoveredValue18 = (double)(arg1);
      double recoveredValue19 = (recoveredValue17 / recoveredValue18);
      double recoveredValue20 = java.lang.Math.ceil((double)(recoveredValue19));
      int recoveredValue21 = (int)(recoveredValue20);
      int recoveredValue22 = (recoveredValue12 + recoveredValue21);
      this.spr_u2031_ = recoveredValue22;
      int recoveredValue23 = (1 << arg1);
      this.spr_u00B6_ = recoveredValue23;
      int recoveredValue24 = (1 << arg1);
      int recoveredValue25 = (recoveredValue24 - 1);
      int recoveredValue26 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2031_;
      int recoveredValue27 = (recoveredValue25 * recoveredValue26);
      int recoveredValue28 = (recoveredValue27 + 1);
      int recoveredValue29 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2031_;
      int recoveredValue30 = (recoveredValue28 + recoveredValue29);
      double recoveredValue31 = (double)(recoveredValue30);
      double recoveredValue32 = (double)(arg2);
      double recoveredValue33 = (recoveredValue31 / recoveredValue32);
      double recoveredValue34 = java.lang.Math.ceil((double)(recoveredValue33));
      int recoveredValue35 = (int)(recoveredValue34);
      this.spr_u2021_ = recoveredValue35;
      int recoveredValue36 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00A9_;
      byte[] recoveredValue37 = new byte[recoveredValue36];
      this.spr_u2022_ = recoveredValue37;
      int recoveredValue38 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00A9_;
      byte[] recoveredValue39 = new byte[recoveredValue38];
      this.spr_u2018_ = recoveredValue39;
      int recoveredValue40 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00A9_;
      byte[] recoveredValue41 = new byte[recoveredValue40];
      this.spr_u203C_ = recoveredValue41;
      int recoveredValue42 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00A9_;
      int recoveredValue43 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2031_;
      int recoveredValue44 = (recoveredValue42 * recoveredValue43);
      byte[] recoveredValue45 = new byte[recoveredValue44];
      this.spr_u201C_ = recoveredValue45;
      ((com.spire.presentation.packages.sprrhf)(this)).spr_u2546__u203B_((byte[])(arg3));
      return;
   }

   public sprrhf(com.spire.presentation.packages.sprgf arg0, byte[][] arg1, int[] arg2) {
      super();
      int recoveredValue0 = arg2[0];
      this.spr_u00AE_ = recoveredValue0;
      int recoveredValue1 = arg2[1];
      this.spr_u2019_ = recoveredValue1;
      int recoveredValue2 = arg2[2];
      this.spr_u2021_ = recoveredValue2;
      int recoveredValue3 = arg2[3];
      this.spr_u2020_ = recoveredValue3;
      this.spr_u201D_ = arg0;
      com.spire.presentation.packages.spraze recoveredValue6 = new com.spire.presentation.packages.spraze((com.spire.presentation.packages.sprgf)((((com.spire.presentation.packages.sprrhf)(this)).spr_u201D_)));
      this.spr_u2026_ = recoveredValue6;
      com.spire.presentation.packages.sprgf recoveredValue7 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u201D_;
      int recoveredValue8 = ((com.spire.presentation.packages.sprgf)(recoveredValue7)).spr_u2522__uFEFF__u2014_();
      this.spr_u00A9_ = recoveredValue8;
      int recoveredValue9 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00A9_;
      int recoveredValue10 = (recoveredValue9 << 3);
      double recoveredValue11 = (double)(recoveredValue10);
      int recoveredValue12 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2020_;
      double recoveredValue13 = (double)(recoveredValue12);
      double recoveredValue14 = (recoveredValue11 / recoveredValue13);
      double recoveredValue15 = java.lang.Math.ceil((double)(recoveredValue14));
      int recoveredValue16 = (int)(recoveredValue15);
      int recoveredValue17 = recoveredValue16;
      int recoveredValue18 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2020_;
      int recoveredValue19 = (recoveredValue16 << recoveredValue18);
      int recoveredValue20 = (recoveredValue19 + 1);
      int recoveredValue21 = this.spr_u2539__u203B_((int)(recoveredValue20));
      int recoveredValue22 = recoveredValue21;
      double recoveredValue23 = (double)(recoveredValue22);
      int recoveredValue24 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2020_;
      double recoveredValue25 = (double)(recoveredValue24);
      double recoveredValue26 = (recoveredValue23 / recoveredValue25);
      double recoveredValue27 = java.lang.Math.ceil((double)(recoveredValue26));
      int recoveredValue28 = (int)(recoveredValue27);
      int recoveredValue29 = (recoveredValue17 + recoveredValue28);
      this.spr_u2031_ = recoveredValue29;
      int recoveredValue30 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2020_;
      int recoveredValue31 = (1 << recoveredValue30);
      this.spr_u00B6_ = recoveredValue31;
      byte[] recoveredValue32 = arg1[0];
      this.spr_u203C_ = recoveredValue32;
      byte[] recoveredValue33 = arg1[1];
      this.spr_u2022_ = recoveredValue33;
      byte[] recoveredValue34 = arg1[2];
      this.spr_u201C_ = recoveredValue34;
      byte[] recoveredValue35 = arg1[3];
      this.spr_u2018_ = recoveredValue35;
      return;
   }

   private sprrhf(com.spire.presentation.packages.sprrhf arg0) {
      super();
      com.spire.presentation.packages.sprgf recoveredValue0 = ((com.spire.presentation.packages.sprrhf)(arg0)).spr_u201D_;
      this.spr_u201D_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprrhf)(arg0)).spr_u00A9_;
      this.spr_u00A9_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprrhf)(arg0)).spr_u2031_;
      this.spr_u2031_ = recoveredValue2;
      com.spire.presentation.packages.spraze recoveredValue3 = ((com.spire.presentation.packages.sprrhf)(arg0)).spr_u2026_;
      this.spr_u2026_ = recoveredValue3;
      byte[] recoveredValue4 = ((com.spire.presentation.packages.sprrhf)(arg0)).spr_u2018_;
      byte[] recoveredValue5 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(recoveredValue4));
      this.spr_u2018_ = recoveredValue5;
      byte[] recoveredValue6 = ((com.spire.presentation.packages.sprrhf)(arg0)).spr_u201C_;
      byte[] recoveredValue7 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(recoveredValue6));
      this.spr_u201C_ = recoveredValue7;
      int recoveredValue8 = ((com.spire.presentation.packages.sprrhf)(arg0)).spr_u00AE_;
      this.spr_u00AE_ = recoveredValue8;
      int recoveredValue9 = ((com.spire.presentation.packages.sprrhf)(arg0)).spr_u2019_;
      this.spr_u2019_ = recoveredValue9;
      int recoveredValue10 = ((com.spire.presentation.packages.sprrhf)(arg0)).spr_u00B6_;
      this.spr_u00B6_ = recoveredValue10;
      int recoveredValue11 = ((com.spire.presentation.packages.sprrhf)(arg0)).spr_u2020_;
      this.spr_u2020_ = recoveredValue11;
      int recoveredValue12 = ((com.spire.presentation.packages.sprrhf)(arg0)).spr_u2021_;
      this.spr_u2021_ = recoveredValue12;
      byte[] recoveredValue13 = ((com.spire.presentation.packages.sprrhf)(arg0)).spr_u2022_;
      byte[] recoveredValue14 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(recoveredValue13));
      this.spr_u2022_ = recoveredValue14;
      byte[] recoveredValue15 = ((com.spire.presentation.packages.sprrhf)(arg0)).spr_u203C_;
      byte[] recoveredValue16 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(recoveredValue15));
      this.spr_u203C_ = recoveredValue16;
      return;
   }

   public sprrhf(com.spire.presentation.packages.sprgf arg0, int arg1, int arg2) {
      super();
      this.spr_u2020_ = arg1;
      this.spr_u201D_ = arg0;
      com.spire.presentation.packages.spraze recoveredValue2 = new com.spire.presentation.packages.spraze((com.spire.presentation.packages.sprgf)((((com.spire.presentation.packages.sprrhf)(this)).spr_u201D_)));
      this.spr_u2026_ = recoveredValue2;
      com.spire.presentation.packages.sprgf recoveredValue3 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u201D_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprgf)(recoveredValue3)).spr_u2522__uFEFF__u2014_();
      this.spr_u00A9_ = recoveredValue4;
      int recoveredValue5 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00A9_;
      int recoveredValue6 = (recoveredValue5 << 3);
      double recoveredValue7 = (double)(recoveredValue6);
      double recoveredValue8 = (double)(arg1);
      double recoveredValue9 = (recoveredValue7 / recoveredValue8);
      double recoveredValue10 = java.lang.Math.ceil((double)(recoveredValue9));
      int recoveredValue11 = (int)(recoveredValue10);
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = (recoveredValue11 << arg1);
      int recoveredValue14 = (recoveredValue13 + 1);
      int recoveredValue15 = this.spr_u2539__u203B_((int)(recoveredValue14));
      int recoveredValue16 = recoveredValue15;
      double recoveredValue17 = (double)(recoveredValue16);
      double recoveredValue18 = (double)(arg1);
      double recoveredValue19 = (recoveredValue17 / recoveredValue18);
      double recoveredValue20 = java.lang.Math.ceil((double)(recoveredValue19));
      int recoveredValue21 = (int)(recoveredValue20);
      int recoveredValue22 = (recoveredValue12 + recoveredValue21);
      this.spr_u2031_ = recoveredValue22;
      int recoveredValue23 = (1 << arg1);
      this.spr_u00B6_ = recoveredValue23;
      int recoveredValue24 = (1 << arg1);
      int recoveredValue25 = (recoveredValue24 - 1);
      int recoveredValue26 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2031_;
      int recoveredValue27 = (recoveredValue25 * recoveredValue26);
      int recoveredValue28 = (recoveredValue27 + 1);
      int recoveredValue29 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2031_;
      int recoveredValue30 = (recoveredValue28 + recoveredValue29);
      double recoveredValue31 = (double)(recoveredValue30);
      double recoveredValue32 = (double)(arg2);
      double recoveredValue33 = (recoveredValue31 / recoveredValue32);
      double recoveredValue34 = java.lang.Math.ceil((double)(recoveredValue33));
      int recoveredValue35 = (int)(recoveredValue34);
      this.spr_u2021_ = recoveredValue35;
      int recoveredValue36 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00A9_;
      byte[] recoveredValue37 = new byte[recoveredValue36];
      this.spr_u2022_ = recoveredValue37;
      int recoveredValue38 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00A9_;
      byte[] recoveredValue39 = new byte[recoveredValue38];
      this.spr_u2018_ = recoveredValue39;
      int recoveredValue40 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00A9_;
      byte[] recoveredValue41 = new byte[recoveredValue40];
      this.spr_u203C_ = recoveredValue41;
      int recoveredValue42 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u00A9_;
      int recoveredValue43 = ((com.spire.presentation.packages.sprrhf)(this)).spr_u2031_;
      int recoveredValue44 = (recoveredValue42 * recoveredValue43);
      byte[] recoveredValue45 = new byte[recoveredValue44];
      this.spr_u201C_ = recoveredValue45;
      return;
   }
}
