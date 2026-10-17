package com.spire.presentation.packages;

public class sprufba {
   private sprpea spr_u2019_;
   public static final byte spr_u00B6_ = 3;
   public static final byte spr_u201C_ = 1;
   public static final byte spr_u2018_ = 0;
   private static final int spr_u2020_ = 128;
   private sprvfba spr_u2026_ = null;
   public static final byte spr_u203C_ = 5;
   public static final byte spr_u201D_ = 2;
   public static final byte spr_u2031_ = 4;

   public sprsaba spr_u2505__u322F__u20E0_/* $VF was: spr┅㈯⃠ */() {
      this.spr_u2026_.spr_u25A9__u322C__u20DD_/* $VF was: spr▩㈬⃝ */((short)5);
      sprwvn sprwvn = this.spr_u2501__u322F__u20E0_/* $VF was: spr━㈯⃠ */(this.spr_u2026_);

      int a;
      for (int l = a = 0; l < sprwvn.size(); l = a) {
         ((sprrzaa)sprwvn.get(a)).spr_u2588__u322C__u20DD_/* $VF was: spr█㈬⃝ */(a++);
      }

      sprsaba sprsaba = new sprsaba();

      int ax;
      for (int k = ax = 0; k < sprwvn.size(); k = ax) {
         Object object = sprwvn.get(ax);
         ax++;
         sprsaba.spr_u2476__u322C__u20DD_/* $VF was: spr⑶㈬⃝ */(this.spr_u215A__u322C__u20DD_/* $VF was: spr⅚㈬⃝ */((sprrzaa)object));
      }

      return sprsaba;
   }

   public sprwvn spr_u233E__u322F__u20E0_/* $VF was: spr⌾㈯⃠ */() {
      return this.spr_u2501__u322F__u20E0_/* $VF was: spr━㈯⃠ */(this.spr_u2026_);
   }

   public void spr_u244A__u322F__u20E0_/* $VF was: spr⑊㈯⃠ */(sprvfba sprvfba) {
      this.spr_u2026_ = sprvfba;
   }

   public sprvfba spr_u2510__u322F__u20E0_/* $VF was: spr┐㈯⃠ */() {
      return this.spr_u2026_;
   }

   public void spr_u258F__u322C__u20DD_/* $VF was: spr▏㈬⃝ */() {
   }

   public sprufba() {
      this.spr_u2019_ = null;
   }

   public void spr_u2522__u322C__u20DD_(com.spire.presentation.packages.sprpea arg0) {
      this.spr_u2019_ = arg0;
      com.spire.presentation.packages.spruiba recoveredValue0 = ((com.spire.presentation.packages.sprpea)(arg0)).spr_u2530__u2122_();
      com.spire.presentation.packages.spruiba recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprqaba recoveredValue2 = ((com.spire.presentation.packages.sprpea)(arg0)).spr_u2509__u00A7_();
      com.spire.presentation.packages.sprqaba recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprsaba recoveredValue7 = new com.spire.presentation.packages.sprsaba((int)(((int)((((com.spire.presentation.packages.spruiba)(recoveredValue1)).spr_u250F__u322F__u20E0_())))), (com.spire.presentation.packages.sprdaba)(recoveredValue3), (com.spire.presentation.packages.sprpea)(arg0));
      com.spire.presentation.packages.sprsaba recoveredValue8 = recoveredValue7;
      byte[] recoveredValue9 = this.spr_u21A0__u322F__u20E0_((int)(0), (com.spire.presentation.packages.sprsaba)(recoveredValue8));
      com.spire.presentation.packages.sprrzaa recoveredValue10 = this.spr_u322D__u20DF__u322C__u20DD_((byte[])(recoveredValue9), (com.spire.presentation.packages.sprsaba)(recoveredValue8));
      com.spire.presentation.packages.sprvfba recoveredValue11 = (com.spire.presentation.packages.sprvfba)(recoveredValue10);
      this.spr_u2026_ = recoveredValue11;
      java.lang.Object recoveredValue12 = null;
      java.lang.Object recoveredValue13 = null;
      return;
   }

   public int spr_u25A5__u322C__u20DD_/* $VF was: spr▥㈬⃝ */(sprpea sprpea) {
      spruiba a = sprpea.spr_u2530__u2122_/* $VF was: spr┰™ */();
      sprqaba ax = sprpea.spr_u2509__u00A7_/* $VF was: spr┉§ */();
      a = sprpea.spr_u2530__u2122_/* $VF was: spr┰™ */();
      sprsaba sprsaba = new sprsaba((int)a.spr_u250F__u322F__u20E0_/* $VF was: spr┏㈯⃠ */(), ax, sprpea);
      return this.spr_u2539__u322C__u20DD_/* $VF was: spr┹㈬⃝ */(this.spr_u21A0__u322F__u20E0_/* $VF was: spr↠㈯⃠ */(0, sprsaba)).spr_u2339__u2543_/* $VF was: spr⌹╃ */();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = 4 << 4 ^ 5;
      int i1 = 4 << 4 ^ 3 << 1;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 2;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   private com.spire.presentation.packages.sprwvn spr_u2501__u322F__u20E0_(com.spire.presentation.packages.sprvfba arg0) {
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
      com.spire.presentation.packages.sprwvn recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprwvn recoveredValue3 = ((com.spire.presentation.packages.sprvfba)(arg0)).spr_u21C7__u2018_();
      com.spire.presentation.packages.sprwvn recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprrzaa recoveredValue5 = this.spr_u2247__u322C__u20DD_((com.spire.presentation.packages.sprwvn)(recoveredValue4));
      ((com.spire.presentation.packages.sprvfba)(arg0)).spr_u2504__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(recoveredValue5));
      int recoveredValue6 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(arg0));
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue7);
      int recoveredValue9 = (int)(recoveredValue7);
      looprecoveredValue10: while (true) {
         int recoveredValue11 = ((com.spire.presentation.packages.sprwvn)(recoveredValue4)).size();
         if (recoveredValue9 >= recoveredValue11) {
            return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
         } else {
            java.lang.Object recoveredValue12 = ((com.spire.presentation.packages.sprwvn)(recoveredValue4)).get((int)(recoveredValue8));
            com.spire.presentation.packages.sprrzaa recoveredValue13 = (com.spire.presentation.packages.sprrzaa)((java.lang.Object)(recoveredValue12));
            com.spire.presentation.packages.sprrzaa recoveredValue14 = recoveredValue13;
            boolean recoveredValue15 = ((java.lang.Object)(recoveredValue13) instanceof com.spire.presentation.packages.sprvfba);
            if ((recoveredValue15 ? 1 : 0) == 0) {
               int recoveredValue16 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue14));
               int recoveredValue17 = recoveredValue8 + (1);
               int recoveredValue18 = (int)(recoveredValue17);
               int recoveredValue19 = (int)(recoveredValue17);
               recoveredValue8 = recoveredValue18;
               recoveredValue9 = recoveredValue19;
               continue looprecoveredValue10;
            } else {
               com.spire.presentation.packages.sprvfba recoveredValue20 = (com.spire.presentation.packages.sprvfba)((java.lang.Object)(recoveredValue14));
               com.spire.presentation.packages.sprwvn recoveredValue21 = this.spr_u2501__u322F__u20E0_((com.spire.presentation.packages.sprvfba)(recoveredValue20));
               ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).spr_u233A__u2510_((com.spire.presentation.packages.sprww)(recoveredValue21));
               int recoveredValue22 = recoveredValue8 + (1);
               int recoveredValue23 = (int)(recoveredValue22);
               int recoveredValue24 = (int)(recoveredValue22);
               recoveredValue8 = recoveredValue23;
               recoveredValue9 = recoveredValue24;
               continue looprecoveredValue10;
            }
         }
      }
   }

   private byte[] spr_u21A0__u322F__u20E0_(int did, sprsaba dirStream) {
      byte[] var10000 = new byte[128];
      boolean var10002 = true;
      byte[] a = var10000;
      System.arraycopy(dirStream.spr_u2534__u00AE_(), did * 128, a, 0, 128);
      return a;
   }

   private com.spire.presentation.packages.sprvfba spr_u2539__u322C__u20DD_(byte[] arg0) {
      com.spire.presentation.packages.sprvfba recoveredValue1 = new com.spire.presentation.packages.sprvfba();
      com.spire.presentation.packages.sprvfba recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = this.spr_u2530__u322C__u20DD_((byte[])(arg0));
      ((com.spire.presentation.packages.sprvfba)(recoveredValue2)).spr_u251D__u322C__u20DD_((java.lang.String)(recoveredValue3));
      int recoveredValue4 = this.spr_u233C__u322C__u20DD_((byte[])(arg0));
      ((com.spire.presentation.packages.sprvfba)(recoveredValue2)).spr_u250C__u322F__u20E0_((int)(recoveredValue4));
      int recoveredValue5 = this.spr_u2511__u322C__u20DD_((byte[])(arg0));
      ((com.spire.presentation.packages.sprvfba)(recoveredValue2)).spr_u253E__u2587_((int)(recoveredValue5));
      return (com.spire.presentation.packages.sprvfba)(recoveredValue2);
   }

   private byte[] spr_u215A__u322C__u20DD_(com.spire.presentation.packages.sprrzaa arg0) {
      byte[] recoveredValue0 = new byte[128];
      byte[] recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2013__u322F__u20E0_();
      int recoveredValue3 = ((java.lang.String)(recoveredValue2)).length();
      if (recoveredValue3 <= 31) {
         java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2013__u322F__u20E0_();
         java.lang.String recoveredValue5 = recoveredValue4;
         com.spire.presentation.packages.sprfkha recoveredValue7 = new com.spire.presentation.packages.sprfkha();
         byte[] recoveredValue8 = ((com.spire.presentation.packages.sprfkha)(recoveredValue7)).spr_u2557__u2513_((java.lang.String)(recoveredValue5));
         byte[] recoveredValue9 = recoveredValue8;
         int recoveredValue10 = recoveredValue9.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue8), (int)(0), (java.lang.Object)(recoveredValue1), (int)(0), (int)(recoveredValue10));
         int recoveredValue11 = recoveredValue9.length;
         int recoveredValue12 = (recoveredValue11 + 2);
         byte recoveredValue13 = (byte)(recoveredValue12);
         recoveredValue1[64] = recoveredValue13;
         recoveredValue1[65] = (byte)0;
         short recoveredValue14 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2020__u322F__u20E0_();
         byte recoveredValue15 = (byte)(recoveredValue14);
         recoveredValue1[66] = recoveredValue15;
         com.spire.presentation.packages.sprrzaa recoveredValue16 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2589__u322C__u20DD_();
         if (recoveredValue16 == null) {
            recoveredValue1[68] = (byte)-1;
            recoveredValue1[69] = (byte)-1;
            recoveredValue1[70] = (byte)-1;
            recoveredValue1[71] = (byte)-1;
            com.spire.presentation.packages.sprrzaa recoveredValue17 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
            if (recoveredValue17 == null) {
               recoveredValue1[72] = (byte)-1;
               recoveredValue1[73] = (byte)-1;
               recoveredValue1[74] = (byte)-1;
               recoveredValue1[75] = (byte)-1;
               com.spire.presentation.packages.sprrzaa recoveredValue18 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
               if (recoveredValue18 == null) {
                  recoveredValue1[76] = (byte)-1;
                  recoveredValue1[77] = (byte)-1;
                  recoveredValue1[78] = (byte)-1;
                  recoveredValue1[79] = (byte)-1;
                  int recoveredValue19 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue20 = (recoveredValue19 & 255);
                  byte recoveredValue21 = (byte)(recoveredValue20);
                  recoveredValue1[116] = recoveredValue21;
                  int recoveredValue22 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue23 = (recoveredValue22 >> 8);
                  int recoveredValue24 = (recoveredValue23 & 255);
                  byte recoveredValue25 = (byte)(recoveredValue24);
                  recoveredValue1[117] = recoveredValue25;
                  int recoveredValue26 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue27 = (recoveredValue26 >> 16);
                  int recoveredValue28 = (recoveredValue27 & 255);
                  byte recoveredValue29 = (byte)(recoveredValue28);
                  recoveredValue1[118] = recoveredValue29;
                  int recoveredValue30 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue31 = (recoveredValue30 >> 24);
                  int recoveredValue32 = (recoveredValue31 & 255);
                  byte recoveredValue33 = (byte)(recoveredValue32);
                  recoveredValue1[119] = recoveredValue33;
                  int recoveredValue34 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue35 = (recoveredValue34 & 255);
                  byte recoveredValue36 = (byte)(recoveredValue35);
                  recoveredValue1[120] = recoveredValue36;
                  int recoveredValue37 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue38 = (recoveredValue37 >> 8);
                  int recoveredValue39 = (recoveredValue38 & 255);
                  byte recoveredValue40 = (byte)(recoveredValue39);
                  recoveredValue1[121] = recoveredValue40;
                  int recoveredValue41 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue42 = (recoveredValue41 >> 16);
                  int recoveredValue43 = (recoveredValue42 & 255);
                  byte recoveredValue44 = (byte)(recoveredValue43);
                  recoveredValue1[122] = recoveredValue44;
                  int recoveredValue45 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue46 = (recoveredValue45 >> 24);
                  int recoveredValue47 = (recoveredValue46 & 255);
                  byte recoveredValue48 = (byte)(recoveredValue47);
                  recoveredValue1[123] = recoveredValue48;
                  return (byte[])(recoveredValue1);
               } else {
                  com.spire.presentation.packages.sprrzaa recoveredValue49 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue50 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue49)).spr_u257E__u322C__u20DD_();
                  int recoveredValue51 = (recoveredValue50 & 255);
                  byte recoveredValue52 = (byte)(recoveredValue51);
                  recoveredValue1[76] = recoveredValue52;
                  com.spire.presentation.packages.sprrzaa recoveredValue53 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue54 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue53)).spr_u257E__u322C__u20DD_();
                  int recoveredValue55 = (recoveredValue54 >> 8);
                  int recoveredValue56 = (recoveredValue55 & 255);
                  byte recoveredValue57 = (byte)(recoveredValue56);
                  recoveredValue1[77] = recoveredValue57;
                  com.spire.presentation.packages.sprrzaa recoveredValue58 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue59 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue58)).spr_u257E__u322C__u20DD_();
                  int recoveredValue60 = (recoveredValue59 >> 16);
                  int recoveredValue61 = (recoveredValue60 & 255);
                  byte recoveredValue62 = (byte)(recoveredValue61);
                  recoveredValue1[78] = recoveredValue62;
                  com.spire.presentation.packages.sprrzaa recoveredValue63 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue64 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue63)).spr_u257E__u322C__u20DD_();
                  int recoveredValue65 = (recoveredValue64 >> 24);
                  int recoveredValue66 = (recoveredValue65 & 255);
                  byte recoveredValue67 = (byte)(recoveredValue66);
                  recoveredValue1[79] = recoveredValue67;
                  int recoveredValue68 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue69 = (recoveredValue68 & 255);
                  byte recoveredValue70 = (byte)(recoveredValue69);
                  recoveredValue1[116] = recoveredValue70;
                  int recoveredValue71 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue72 = (recoveredValue71 >> 8);
                  int recoveredValue73 = (recoveredValue72 & 255);
                  byte recoveredValue74 = (byte)(recoveredValue73);
                  recoveredValue1[117] = recoveredValue74;
                  int recoveredValue75 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue76 = (recoveredValue75 >> 16);
                  int recoveredValue77 = (recoveredValue76 & 255);
                  byte recoveredValue78 = (byte)(recoveredValue77);
                  recoveredValue1[118] = recoveredValue78;
                  int recoveredValue79 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue80 = (recoveredValue79 >> 24);
                  int recoveredValue81 = (recoveredValue80 & 255);
                  byte recoveredValue82 = (byte)(recoveredValue81);
                  recoveredValue1[119] = recoveredValue82;
                  int recoveredValue83 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue84 = (recoveredValue83 & 255);
                  byte recoveredValue85 = (byte)(recoveredValue84);
                  recoveredValue1[120] = recoveredValue85;
                  int recoveredValue86 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue87 = (recoveredValue86 >> 8);
                  int recoveredValue88 = (recoveredValue87 & 255);
                  byte recoveredValue89 = (byte)(recoveredValue88);
                  recoveredValue1[121] = recoveredValue89;
                  int recoveredValue90 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue91 = (recoveredValue90 >> 16);
                  int recoveredValue92 = (recoveredValue91 & 255);
                  byte recoveredValue93 = (byte)(recoveredValue92);
                  recoveredValue1[122] = recoveredValue93;
                  int recoveredValue94 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue95 = (recoveredValue94 >> 24);
                  int recoveredValue96 = (recoveredValue95 & 255);
                  byte recoveredValue97 = (byte)(recoveredValue96);
                  recoveredValue1[123] = recoveredValue97;
                  return (byte[])(recoveredValue1);
               }
            } else {
               com.spire.presentation.packages.sprrzaa recoveredValue98 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
               int recoveredValue99 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue98)).spr_u257E__u322C__u20DD_();
               int recoveredValue100 = (recoveredValue99 & 255);
               byte recoveredValue101 = (byte)(recoveredValue100);
               recoveredValue1[72] = recoveredValue101;
               com.spire.presentation.packages.sprrzaa recoveredValue102 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
               int recoveredValue103 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue102)).spr_u257E__u322C__u20DD_();
               int recoveredValue104 = (recoveredValue103 >> 8);
               int recoveredValue105 = (recoveredValue104 & 255);
               byte recoveredValue106 = (byte)(recoveredValue105);
               recoveredValue1[73] = recoveredValue106;
               com.spire.presentation.packages.sprrzaa recoveredValue107 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
               int recoveredValue108 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue107)).spr_u257E__u322C__u20DD_();
               int recoveredValue109 = (recoveredValue108 >> 16);
               int recoveredValue110 = (recoveredValue109 & 255);
               byte recoveredValue111 = (byte)(recoveredValue110);
               recoveredValue1[74] = recoveredValue111;
               com.spire.presentation.packages.sprrzaa recoveredValue112 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
               int recoveredValue113 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue112)).spr_u257E__u322C__u20DD_();
               int recoveredValue114 = (recoveredValue113 >> 24);
               int recoveredValue115 = (recoveredValue114 & 255);
               byte recoveredValue116 = (byte)(recoveredValue115);
               recoveredValue1[75] = recoveredValue116;
               com.spire.presentation.packages.sprrzaa recoveredValue117 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
               if (recoveredValue117 == null) {
                  recoveredValue1[76] = (byte)-1;
                  recoveredValue1[77] = (byte)-1;
                  recoveredValue1[78] = (byte)-1;
                  recoveredValue1[79] = (byte)-1;
                  int recoveredValue118 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue119 = (recoveredValue118 & 255);
                  byte recoveredValue120 = (byte)(recoveredValue119);
                  recoveredValue1[116] = recoveredValue120;
                  int recoveredValue121 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue122 = (recoveredValue121 >> 8);
                  int recoveredValue123 = (recoveredValue122 & 255);
                  byte recoveredValue124 = (byte)(recoveredValue123);
                  recoveredValue1[117] = recoveredValue124;
                  int recoveredValue125 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue126 = (recoveredValue125 >> 16);
                  int recoveredValue127 = (recoveredValue126 & 255);
                  byte recoveredValue128 = (byte)(recoveredValue127);
                  recoveredValue1[118] = recoveredValue128;
                  int recoveredValue129 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue130 = (recoveredValue129 >> 24);
                  int recoveredValue131 = (recoveredValue130 & 255);
                  byte recoveredValue132 = (byte)(recoveredValue131);
                  recoveredValue1[119] = recoveredValue132;
                  int recoveredValue133 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue134 = (recoveredValue133 & 255);
                  byte recoveredValue135 = (byte)(recoveredValue134);
                  recoveredValue1[120] = recoveredValue135;
                  int recoveredValue136 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue137 = (recoveredValue136 >> 8);
                  int recoveredValue138 = (recoveredValue137 & 255);
                  byte recoveredValue139 = (byte)(recoveredValue138);
                  recoveredValue1[121] = recoveredValue139;
                  int recoveredValue140 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue141 = (recoveredValue140 >> 16);
                  int recoveredValue142 = (recoveredValue141 & 255);
                  byte recoveredValue143 = (byte)(recoveredValue142);
                  recoveredValue1[122] = recoveredValue143;
                  int recoveredValue144 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue145 = (recoveredValue144 >> 24);
                  int recoveredValue146 = (recoveredValue145 & 255);
                  byte recoveredValue147 = (byte)(recoveredValue146);
                  recoveredValue1[123] = recoveredValue147;
                  return (byte[])(recoveredValue1);
               } else {
                  com.spire.presentation.packages.sprrzaa recoveredValue148 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue149 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue148)).spr_u257E__u322C__u20DD_();
                  int recoveredValue150 = (recoveredValue149 & 255);
                  byte recoveredValue151 = (byte)(recoveredValue150);
                  recoveredValue1[76] = recoveredValue151;
                  com.spire.presentation.packages.sprrzaa recoveredValue152 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue153 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue152)).spr_u257E__u322C__u20DD_();
                  int recoveredValue154 = (recoveredValue153 >> 8);
                  int recoveredValue155 = (recoveredValue154 & 255);
                  byte recoveredValue156 = (byte)(recoveredValue155);
                  recoveredValue1[77] = recoveredValue156;
                  com.spire.presentation.packages.sprrzaa recoveredValue157 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue158 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue157)).spr_u257E__u322C__u20DD_();
                  int recoveredValue159 = (recoveredValue158 >> 16);
                  int recoveredValue160 = (recoveredValue159 & 255);
                  byte recoveredValue161 = (byte)(recoveredValue160);
                  recoveredValue1[78] = recoveredValue161;
                  com.spire.presentation.packages.sprrzaa recoveredValue162 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue163 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue162)).spr_u257E__u322C__u20DD_();
                  int recoveredValue164 = (recoveredValue163 >> 24);
                  int recoveredValue165 = (recoveredValue164 & 255);
                  byte recoveredValue166 = (byte)(recoveredValue165);
                  recoveredValue1[79] = recoveredValue166;
                  int recoveredValue167 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue168 = (recoveredValue167 & 255);
                  byte recoveredValue169 = (byte)(recoveredValue168);
                  recoveredValue1[116] = recoveredValue169;
                  int recoveredValue170 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue171 = (recoveredValue170 >> 8);
                  int recoveredValue172 = (recoveredValue171 & 255);
                  byte recoveredValue173 = (byte)(recoveredValue172);
                  recoveredValue1[117] = recoveredValue173;
                  int recoveredValue174 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue175 = (recoveredValue174 >> 16);
                  int recoveredValue176 = (recoveredValue175 & 255);
                  byte recoveredValue177 = (byte)(recoveredValue176);
                  recoveredValue1[118] = recoveredValue177;
                  int recoveredValue178 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue179 = (recoveredValue178 >> 24);
                  int recoveredValue180 = (recoveredValue179 & 255);
                  byte recoveredValue181 = (byte)(recoveredValue180);
                  recoveredValue1[119] = recoveredValue181;
                  int recoveredValue182 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue183 = (recoveredValue182 & 255);
                  byte recoveredValue184 = (byte)(recoveredValue183);
                  recoveredValue1[120] = recoveredValue184;
                  int recoveredValue185 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue186 = (recoveredValue185 >> 8);
                  int recoveredValue187 = (recoveredValue186 & 255);
                  byte recoveredValue188 = (byte)(recoveredValue187);
                  recoveredValue1[121] = recoveredValue188;
                  int recoveredValue189 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue190 = (recoveredValue189 >> 16);
                  int recoveredValue191 = (recoveredValue190 & 255);
                  byte recoveredValue192 = (byte)(recoveredValue191);
                  recoveredValue1[122] = recoveredValue192;
                  int recoveredValue193 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue194 = (recoveredValue193 >> 24);
                  int recoveredValue195 = (recoveredValue194 & 255);
                  byte recoveredValue196 = (byte)(recoveredValue195);
                  recoveredValue1[123] = recoveredValue196;
                  return (byte[])(recoveredValue1);
               }
            }
         } else {
            com.spire.presentation.packages.sprrzaa recoveredValue197 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2589__u322C__u20DD_();
            int recoveredValue198 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue197)).spr_u257E__u322C__u20DD_();
            int recoveredValue199 = (recoveredValue198 & 255);
            byte recoveredValue200 = (byte)(recoveredValue199);
            recoveredValue1[68] = recoveredValue200;
            com.spire.presentation.packages.sprrzaa recoveredValue201 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2589__u322C__u20DD_();
            int recoveredValue202 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue201)).spr_u257E__u322C__u20DD_();
            int recoveredValue203 = (recoveredValue202 >> 8);
            int recoveredValue204 = (recoveredValue203 & 255);
            byte recoveredValue205 = (byte)(recoveredValue204);
            recoveredValue1[69] = recoveredValue205;
            com.spire.presentation.packages.sprrzaa recoveredValue206 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2589__u322C__u20DD_();
            int recoveredValue207 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue206)).spr_u257E__u322C__u20DD_();
            int recoveredValue208 = (recoveredValue207 >> 16);
            int recoveredValue209 = (recoveredValue208 & 255);
            byte recoveredValue210 = (byte)(recoveredValue209);
            recoveredValue1[70] = recoveredValue210;
            com.spire.presentation.packages.sprrzaa recoveredValue211 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2589__u322C__u20DD_();
            int recoveredValue212 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue211)).spr_u257E__u322C__u20DD_();
            int recoveredValue213 = (recoveredValue212 >> 24);
            int recoveredValue214 = (recoveredValue213 & 255);
            byte recoveredValue215 = (byte)(recoveredValue214);
            recoveredValue1[71] = recoveredValue215;
            com.spire.presentation.packages.sprrzaa recoveredValue216 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
            if (recoveredValue216 == null) {
               recoveredValue1[72] = (byte)-1;
               recoveredValue1[73] = (byte)-1;
               recoveredValue1[74] = (byte)-1;
               recoveredValue1[75] = (byte)-1;
               com.spire.presentation.packages.sprrzaa recoveredValue217 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
               if (recoveredValue217 == null) {
                  recoveredValue1[76] = (byte)-1;
                  recoveredValue1[77] = (byte)-1;
                  recoveredValue1[78] = (byte)-1;
                  recoveredValue1[79] = (byte)-1;
                  int recoveredValue218 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue219 = (recoveredValue218 & 255);
                  byte recoveredValue220 = (byte)(recoveredValue219);
                  recoveredValue1[116] = recoveredValue220;
                  int recoveredValue221 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue222 = (recoveredValue221 >> 8);
                  int recoveredValue223 = (recoveredValue222 & 255);
                  byte recoveredValue224 = (byte)(recoveredValue223);
                  recoveredValue1[117] = recoveredValue224;
                  int recoveredValue225 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue226 = (recoveredValue225 >> 16);
                  int recoveredValue227 = (recoveredValue226 & 255);
                  byte recoveredValue228 = (byte)(recoveredValue227);
                  recoveredValue1[118] = recoveredValue228;
                  int recoveredValue229 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue230 = (recoveredValue229 >> 24);
                  int recoveredValue231 = (recoveredValue230 & 255);
                  byte recoveredValue232 = (byte)(recoveredValue231);
                  recoveredValue1[119] = recoveredValue232;
                  int recoveredValue233 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue234 = (recoveredValue233 & 255);
                  byte recoveredValue235 = (byte)(recoveredValue234);
                  recoveredValue1[120] = recoveredValue235;
                  int recoveredValue236 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue237 = (recoveredValue236 >> 8);
                  int recoveredValue238 = (recoveredValue237 & 255);
                  byte recoveredValue239 = (byte)(recoveredValue238);
                  recoveredValue1[121] = recoveredValue239;
                  int recoveredValue240 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue241 = (recoveredValue240 >> 16);
                  int recoveredValue242 = (recoveredValue241 & 255);
                  byte recoveredValue243 = (byte)(recoveredValue242);
                  recoveredValue1[122] = recoveredValue243;
                  int recoveredValue244 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue245 = (recoveredValue244 >> 24);
                  int recoveredValue246 = (recoveredValue245 & 255);
                  byte recoveredValue247 = (byte)(recoveredValue246);
                  recoveredValue1[123] = recoveredValue247;
                  return (byte[])(recoveredValue1);
               } else {
                  com.spire.presentation.packages.sprrzaa recoveredValue248 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue249 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue248)).spr_u257E__u322C__u20DD_();
                  int recoveredValue250 = (recoveredValue249 & 255);
                  byte recoveredValue251 = (byte)(recoveredValue250);
                  recoveredValue1[76] = recoveredValue251;
                  com.spire.presentation.packages.sprrzaa recoveredValue252 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue253 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue252)).spr_u257E__u322C__u20DD_();
                  int recoveredValue254 = (recoveredValue253 >> 8);
                  int recoveredValue255 = (recoveredValue254 & 255);
                  byte recoveredValue256 = (byte)(recoveredValue255);
                  recoveredValue1[77] = recoveredValue256;
                  com.spire.presentation.packages.sprrzaa recoveredValue257 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue258 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue257)).spr_u257E__u322C__u20DD_();
                  int recoveredValue259 = (recoveredValue258 >> 16);
                  int recoveredValue260 = (recoveredValue259 & 255);
                  byte recoveredValue261 = (byte)(recoveredValue260);
                  recoveredValue1[78] = recoveredValue261;
                  com.spire.presentation.packages.sprrzaa recoveredValue262 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue263 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue262)).spr_u257E__u322C__u20DD_();
                  int recoveredValue264 = (recoveredValue263 >> 24);
                  int recoveredValue265 = (recoveredValue264 & 255);
                  byte recoveredValue266 = (byte)(recoveredValue265);
                  recoveredValue1[79] = recoveredValue266;
                  int recoveredValue267 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue268 = (recoveredValue267 & 255);
                  byte recoveredValue269 = (byte)(recoveredValue268);
                  recoveredValue1[116] = recoveredValue269;
                  int recoveredValue270 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue271 = (recoveredValue270 >> 8);
                  int recoveredValue272 = (recoveredValue271 & 255);
                  byte recoveredValue273 = (byte)(recoveredValue272);
                  recoveredValue1[117] = recoveredValue273;
                  int recoveredValue274 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue275 = (recoveredValue274 >> 16);
                  int recoveredValue276 = (recoveredValue275 & 255);
                  byte recoveredValue277 = (byte)(recoveredValue276);
                  recoveredValue1[118] = recoveredValue277;
                  int recoveredValue278 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue279 = (recoveredValue278 >> 24);
                  int recoveredValue280 = (recoveredValue279 & 255);
                  byte recoveredValue281 = (byte)(recoveredValue280);
                  recoveredValue1[119] = recoveredValue281;
                  int recoveredValue282 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue283 = (recoveredValue282 & 255);
                  byte recoveredValue284 = (byte)(recoveredValue283);
                  recoveredValue1[120] = recoveredValue284;
                  int recoveredValue285 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue286 = (recoveredValue285 >> 8);
                  int recoveredValue287 = (recoveredValue286 & 255);
                  byte recoveredValue288 = (byte)(recoveredValue287);
                  recoveredValue1[121] = recoveredValue288;
                  int recoveredValue289 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue290 = (recoveredValue289 >> 16);
                  int recoveredValue291 = (recoveredValue290 & 255);
                  byte recoveredValue292 = (byte)(recoveredValue291);
                  recoveredValue1[122] = recoveredValue292;
                  int recoveredValue293 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue294 = (recoveredValue293 >> 24);
                  int recoveredValue295 = (recoveredValue294 & 255);
                  byte recoveredValue296 = (byte)(recoveredValue295);
                  recoveredValue1[123] = recoveredValue296;
                  return (byte[])(recoveredValue1);
               }
            } else {
               com.spire.presentation.packages.sprrzaa recoveredValue297 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
               int recoveredValue298 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue297)).spr_u257E__u322C__u20DD_();
               int recoveredValue299 = (recoveredValue298 & 255);
               byte recoveredValue300 = (byte)(recoveredValue299);
               recoveredValue1[72] = recoveredValue300;
               com.spire.presentation.packages.sprrzaa recoveredValue301 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
               int recoveredValue302 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue301)).spr_u257E__u322C__u20DD_();
               int recoveredValue303 = (recoveredValue302 >> 8);
               int recoveredValue304 = (recoveredValue303 & 255);
               byte recoveredValue305 = (byte)(recoveredValue304);
               recoveredValue1[73] = recoveredValue305;
               com.spire.presentation.packages.sprrzaa recoveredValue306 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
               int recoveredValue307 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue306)).spr_u257E__u322C__u20DD_();
               int recoveredValue308 = (recoveredValue307 >> 16);
               int recoveredValue309 = (recoveredValue308 & 255);
               byte recoveredValue310 = (byte)(recoveredValue309);
               recoveredValue1[74] = recoveredValue310;
               com.spire.presentation.packages.sprrzaa recoveredValue311 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
               int recoveredValue312 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue311)).spr_u257E__u322C__u20DD_();
               int recoveredValue313 = (recoveredValue312 >> 24);
               int recoveredValue314 = (recoveredValue313 & 255);
               byte recoveredValue315 = (byte)(recoveredValue314);
               recoveredValue1[75] = recoveredValue315;
               com.spire.presentation.packages.sprrzaa recoveredValue316 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
               if (recoveredValue316 == null) {
                  recoveredValue1[76] = (byte)-1;
                  recoveredValue1[77] = (byte)-1;
                  recoveredValue1[78] = (byte)-1;
                  recoveredValue1[79] = (byte)-1;
                  int recoveredValue317 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue318 = (recoveredValue317 & 255);
                  byte recoveredValue319 = (byte)(recoveredValue318);
                  recoveredValue1[116] = recoveredValue319;
                  int recoveredValue320 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue321 = (recoveredValue320 >> 8);
                  int recoveredValue322 = (recoveredValue321 & 255);
                  byte recoveredValue323 = (byte)(recoveredValue322);
                  recoveredValue1[117] = recoveredValue323;
                  int recoveredValue324 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue325 = (recoveredValue324 >> 16);
                  int recoveredValue326 = (recoveredValue325 & 255);
                  byte recoveredValue327 = (byte)(recoveredValue326);
                  recoveredValue1[118] = recoveredValue327;
                  int recoveredValue328 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue329 = (recoveredValue328 >> 24);
                  int recoveredValue330 = (recoveredValue329 & 255);
                  byte recoveredValue331 = (byte)(recoveredValue330);
                  recoveredValue1[119] = recoveredValue331;
                  int recoveredValue332 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue333 = (recoveredValue332 & 255);
                  byte recoveredValue334 = (byte)(recoveredValue333);
                  recoveredValue1[120] = recoveredValue334;
                  int recoveredValue335 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue336 = (recoveredValue335 >> 8);
                  int recoveredValue337 = (recoveredValue336 & 255);
                  byte recoveredValue338 = (byte)(recoveredValue337);
                  recoveredValue1[121] = recoveredValue338;
                  int recoveredValue339 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue340 = (recoveredValue339 >> 16);
                  int recoveredValue341 = (recoveredValue340 & 255);
                  byte recoveredValue342 = (byte)(recoveredValue341);
                  recoveredValue1[122] = recoveredValue342;
                  int recoveredValue343 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue344 = (recoveredValue343 >> 24);
                  int recoveredValue345 = (recoveredValue344 & 255);
                  byte recoveredValue346 = (byte)(recoveredValue345);
                  recoveredValue1[123] = recoveredValue346;
                  return (byte[])(recoveredValue1);
               } else {
                  com.spire.presentation.packages.sprrzaa recoveredValue347 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue348 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue347)).spr_u257E__u322C__u20DD_();
                  int recoveredValue349 = (recoveredValue348 & 255);
                  byte recoveredValue350 = (byte)(recoveredValue349);
                  recoveredValue1[76] = recoveredValue350;
                  com.spire.presentation.packages.sprrzaa recoveredValue351 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue352 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue351)).spr_u257E__u322C__u20DD_();
                  int recoveredValue353 = (recoveredValue352 >> 8);
                  int recoveredValue354 = (recoveredValue353 & 255);
                  byte recoveredValue355 = (byte)(recoveredValue354);
                  recoveredValue1[77] = recoveredValue355;
                  com.spire.presentation.packages.sprrzaa recoveredValue356 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue357 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue356)).spr_u257E__u322C__u20DD_();
                  int recoveredValue358 = (recoveredValue357 >> 16);
                  int recoveredValue359 = (recoveredValue358 & 255);
                  byte recoveredValue360 = (byte)(recoveredValue359);
                  recoveredValue1[78] = recoveredValue360;
                  com.spire.presentation.packages.sprrzaa recoveredValue361 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue362 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue361)).spr_u257E__u322C__u20DD_();
                  int recoveredValue363 = (recoveredValue362 >> 24);
                  int recoveredValue364 = (recoveredValue363 & 255);
                  byte recoveredValue365 = (byte)(recoveredValue364);
                  recoveredValue1[79] = recoveredValue365;
                  int recoveredValue366 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue367 = (recoveredValue366 & 255);
                  byte recoveredValue368 = (byte)(recoveredValue367);
                  recoveredValue1[116] = recoveredValue368;
                  int recoveredValue369 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue370 = (recoveredValue369 >> 8);
                  int recoveredValue371 = (recoveredValue370 & 255);
                  byte recoveredValue372 = (byte)(recoveredValue371);
                  recoveredValue1[117] = recoveredValue372;
                  int recoveredValue373 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue374 = (recoveredValue373 >> 16);
                  int recoveredValue375 = (recoveredValue374 & 255);
                  byte recoveredValue376 = (byte)(recoveredValue375);
                  recoveredValue1[118] = recoveredValue376;
                  int recoveredValue377 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue378 = (recoveredValue377 >> 24);
                  int recoveredValue379 = (recoveredValue378 & 255);
                  byte recoveredValue380 = (byte)(recoveredValue379);
                  recoveredValue1[119] = recoveredValue380;
                  int recoveredValue381 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue382 = (recoveredValue381 & 255);
                  byte recoveredValue383 = (byte)(recoveredValue382);
                  recoveredValue1[120] = recoveredValue383;
                  int recoveredValue384 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue385 = (recoveredValue384 >> 8);
                  int recoveredValue386 = (recoveredValue385 & 255);
                  byte recoveredValue387 = (byte)(recoveredValue386);
                  recoveredValue1[121] = recoveredValue387;
                  int recoveredValue388 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue389 = (recoveredValue388 >> 16);
                  int recoveredValue390 = (recoveredValue389 & 255);
                  byte recoveredValue391 = (byte)(recoveredValue390);
                  recoveredValue1[122] = recoveredValue391;
                  int recoveredValue392 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue393 = (recoveredValue392 >> 24);
                  int recoveredValue394 = (recoveredValue393 & 255);
                  byte recoveredValue395 = (byte)(recoveredValue394);
                  recoveredValue1[123] = recoveredValue395;
                  return (byte[])(recoveredValue1);
               }
            }
         }
      } else {
         java.lang.String recoveredValue396 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2013__u322F__u20E0_();
         java.lang.String recoveredValue397 = ((java.lang.String)(recoveredValue396)).substring((int)(0), (int)(31));
         java.lang.String recoveredValue398 = recoveredValue397;
         com.spire.presentation.packages.sprfkha recoveredValue400 = new com.spire.presentation.packages.sprfkha();
         byte[] recoveredValue401 = ((com.spire.presentation.packages.sprfkha)(recoveredValue400)).spr_u2557__u2513_((java.lang.String)(recoveredValue398));
         byte[] recoveredValue402 = recoveredValue401;
         int recoveredValue403 = recoveredValue402.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue401), (int)(0), (java.lang.Object)(recoveredValue1), (int)(0), (int)(recoveredValue403));
         int recoveredValue404 = recoveredValue402.length;
         int recoveredValue405 = (recoveredValue404 + 2);
         byte recoveredValue406 = (byte)(recoveredValue405);
         recoveredValue1[64] = recoveredValue406;
         recoveredValue1[65] = (byte)0;
         short recoveredValue407 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2020__u322F__u20E0_();
         byte recoveredValue408 = (byte)(recoveredValue407);
         recoveredValue1[66] = recoveredValue408;
         com.spire.presentation.packages.sprrzaa recoveredValue409 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2589__u322C__u20DD_();
         if (recoveredValue409 == null) {
            recoveredValue1[68] = (byte)-1;
            recoveredValue1[69] = (byte)-1;
            recoveredValue1[70] = (byte)-1;
            recoveredValue1[71] = (byte)-1;
            com.spire.presentation.packages.sprrzaa recoveredValue410 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
            if (recoveredValue410 == null) {
               recoveredValue1[72] = (byte)-1;
               recoveredValue1[73] = (byte)-1;
               recoveredValue1[74] = (byte)-1;
               recoveredValue1[75] = (byte)-1;
               com.spire.presentation.packages.sprrzaa recoveredValue411 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
               if (recoveredValue411 == null) {
                  recoveredValue1[76] = (byte)-1;
                  recoveredValue1[77] = (byte)-1;
                  recoveredValue1[78] = (byte)-1;
                  recoveredValue1[79] = (byte)-1;
                  int recoveredValue412 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue413 = (recoveredValue412 & 255);
                  byte recoveredValue414 = (byte)(recoveredValue413);
                  recoveredValue1[116] = recoveredValue414;
                  int recoveredValue415 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue416 = (recoveredValue415 >> 8);
                  int recoveredValue417 = (recoveredValue416 & 255);
                  byte recoveredValue418 = (byte)(recoveredValue417);
                  recoveredValue1[117] = recoveredValue418;
                  int recoveredValue419 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue420 = (recoveredValue419 >> 16);
                  int recoveredValue421 = (recoveredValue420 & 255);
                  byte recoveredValue422 = (byte)(recoveredValue421);
                  recoveredValue1[118] = recoveredValue422;
                  int recoveredValue423 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue424 = (recoveredValue423 >> 24);
                  int recoveredValue425 = (recoveredValue424 & 255);
                  byte recoveredValue426 = (byte)(recoveredValue425);
                  recoveredValue1[119] = recoveredValue426;
                  int recoveredValue427 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue428 = (recoveredValue427 & 255);
                  byte recoveredValue429 = (byte)(recoveredValue428);
                  recoveredValue1[120] = recoveredValue429;
                  int recoveredValue430 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue431 = (recoveredValue430 >> 8);
                  int recoveredValue432 = (recoveredValue431 & 255);
                  byte recoveredValue433 = (byte)(recoveredValue432);
                  recoveredValue1[121] = recoveredValue433;
                  int recoveredValue434 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue435 = (recoveredValue434 >> 16);
                  int recoveredValue436 = (recoveredValue435 & 255);
                  byte recoveredValue437 = (byte)(recoveredValue436);
                  recoveredValue1[122] = recoveredValue437;
                  int recoveredValue438 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue439 = (recoveredValue438 >> 24);
                  int recoveredValue440 = (recoveredValue439 & 255);
                  byte recoveredValue441 = (byte)(recoveredValue440);
                  recoveredValue1[123] = recoveredValue441;
                  return (byte[])(recoveredValue1);
               } else {
                  com.spire.presentation.packages.sprrzaa recoveredValue442 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue443 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue442)).spr_u257E__u322C__u20DD_();
                  int recoveredValue444 = (recoveredValue443 & 255);
                  byte recoveredValue445 = (byte)(recoveredValue444);
                  recoveredValue1[76] = recoveredValue445;
                  com.spire.presentation.packages.sprrzaa recoveredValue446 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue447 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue446)).spr_u257E__u322C__u20DD_();
                  int recoveredValue448 = (recoveredValue447 >> 8);
                  int recoveredValue449 = (recoveredValue448 & 255);
                  byte recoveredValue450 = (byte)(recoveredValue449);
                  recoveredValue1[77] = recoveredValue450;
                  com.spire.presentation.packages.sprrzaa recoveredValue451 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue452 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue451)).spr_u257E__u322C__u20DD_();
                  int recoveredValue453 = (recoveredValue452 >> 16);
                  int recoveredValue454 = (recoveredValue453 & 255);
                  byte recoveredValue455 = (byte)(recoveredValue454);
                  recoveredValue1[78] = recoveredValue455;
                  com.spire.presentation.packages.sprrzaa recoveredValue456 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue457 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue456)).spr_u257E__u322C__u20DD_();
                  int recoveredValue458 = (recoveredValue457 >> 24);
                  int recoveredValue459 = (recoveredValue458 & 255);
                  byte recoveredValue460 = (byte)(recoveredValue459);
                  recoveredValue1[79] = recoveredValue460;
                  int recoveredValue461 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue462 = (recoveredValue461 & 255);
                  byte recoveredValue463 = (byte)(recoveredValue462);
                  recoveredValue1[116] = recoveredValue463;
                  int recoveredValue464 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue465 = (recoveredValue464 >> 8);
                  int recoveredValue466 = (recoveredValue465 & 255);
                  byte recoveredValue467 = (byte)(recoveredValue466);
                  recoveredValue1[117] = recoveredValue467;
                  int recoveredValue468 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue469 = (recoveredValue468 >> 16);
                  int recoveredValue470 = (recoveredValue469 & 255);
                  byte recoveredValue471 = (byte)(recoveredValue470);
                  recoveredValue1[118] = recoveredValue471;
                  int recoveredValue472 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue473 = (recoveredValue472 >> 24);
                  int recoveredValue474 = (recoveredValue473 & 255);
                  byte recoveredValue475 = (byte)(recoveredValue474);
                  recoveredValue1[119] = recoveredValue475;
                  int recoveredValue476 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue477 = (recoveredValue476 & 255);
                  byte recoveredValue478 = (byte)(recoveredValue477);
                  recoveredValue1[120] = recoveredValue478;
                  int recoveredValue479 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue480 = (recoveredValue479 >> 8);
                  int recoveredValue481 = (recoveredValue480 & 255);
                  byte recoveredValue482 = (byte)(recoveredValue481);
                  recoveredValue1[121] = recoveredValue482;
                  int recoveredValue483 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue484 = (recoveredValue483 >> 16);
                  int recoveredValue485 = (recoveredValue484 & 255);
                  byte recoveredValue486 = (byte)(recoveredValue485);
                  recoveredValue1[122] = recoveredValue486;
                  int recoveredValue487 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue488 = (recoveredValue487 >> 24);
                  int recoveredValue489 = (recoveredValue488 & 255);
                  byte recoveredValue490 = (byte)(recoveredValue489);
                  recoveredValue1[123] = recoveredValue490;
                  return (byte[])(recoveredValue1);
               }
            } else {
               com.spire.presentation.packages.sprrzaa recoveredValue491 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
               int recoveredValue492 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue491)).spr_u257E__u322C__u20DD_();
               int recoveredValue493 = (recoveredValue492 & 255);
               byte recoveredValue494 = (byte)(recoveredValue493);
               recoveredValue1[72] = recoveredValue494;
               com.spire.presentation.packages.sprrzaa recoveredValue495 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
               int recoveredValue496 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue495)).spr_u257E__u322C__u20DD_();
               int recoveredValue497 = (recoveredValue496 >> 8);
               int recoveredValue498 = (recoveredValue497 & 255);
               byte recoveredValue499 = (byte)(recoveredValue498);
               recoveredValue1[73] = recoveredValue499;
               com.spire.presentation.packages.sprrzaa recoveredValue500 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
               int recoveredValue501 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue500)).spr_u257E__u322C__u20DD_();
               int recoveredValue502 = (recoveredValue501 >> 16);
               int recoveredValue503 = (recoveredValue502 & 255);
               byte recoveredValue504 = (byte)(recoveredValue503);
               recoveredValue1[74] = recoveredValue504;
               com.spire.presentation.packages.sprrzaa recoveredValue505 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
               int recoveredValue506 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue505)).spr_u257E__u322C__u20DD_();
               int recoveredValue507 = (recoveredValue506 >> 24);
               int recoveredValue508 = (recoveredValue507 & 255);
               byte recoveredValue509 = (byte)(recoveredValue508);
               recoveredValue1[75] = recoveredValue509;
               com.spire.presentation.packages.sprrzaa recoveredValue510 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
               if (recoveredValue510 == null) {
                  recoveredValue1[76] = (byte)-1;
                  recoveredValue1[77] = (byte)-1;
                  recoveredValue1[78] = (byte)-1;
                  recoveredValue1[79] = (byte)-1;
                  int recoveredValue511 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue512 = (recoveredValue511 & 255);
                  byte recoveredValue513 = (byte)(recoveredValue512);
                  recoveredValue1[116] = recoveredValue513;
                  int recoveredValue514 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue515 = (recoveredValue514 >> 8);
                  int recoveredValue516 = (recoveredValue515 & 255);
                  byte recoveredValue517 = (byte)(recoveredValue516);
                  recoveredValue1[117] = recoveredValue517;
                  int recoveredValue518 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue519 = (recoveredValue518 >> 16);
                  int recoveredValue520 = (recoveredValue519 & 255);
                  byte recoveredValue521 = (byte)(recoveredValue520);
                  recoveredValue1[118] = recoveredValue521;
                  int recoveredValue522 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue523 = (recoveredValue522 >> 24);
                  int recoveredValue524 = (recoveredValue523 & 255);
                  byte recoveredValue525 = (byte)(recoveredValue524);
                  recoveredValue1[119] = recoveredValue525;
                  int recoveredValue526 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue527 = (recoveredValue526 & 255);
                  byte recoveredValue528 = (byte)(recoveredValue527);
                  recoveredValue1[120] = recoveredValue528;
                  int recoveredValue529 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue530 = (recoveredValue529 >> 8);
                  int recoveredValue531 = (recoveredValue530 & 255);
                  byte recoveredValue532 = (byte)(recoveredValue531);
                  recoveredValue1[121] = recoveredValue532;
                  int recoveredValue533 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue534 = (recoveredValue533 >> 16);
                  int recoveredValue535 = (recoveredValue534 & 255);
                  byte recoveredValue536 = (byte)(recoveredValue535);
                  recoveredValue1[122] = recoveredValue536;
                  int recoveredValue537 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue538 = (recoveredValue537 >> 24);
                  int recoveredValue539 = (recoveredValue538 & 255);
                  byte recoveredValue540 = (byte)(recoveredValue539);
                  recoveredValue1[123] = recoveredValue540;
                  return (byte[])(recoveredValue1);
               } else {
                  com.spire.presentation.packages.sprrzaa recoveredValue541 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue542 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue541)).spr_u257E__u322C__u20DD_();
                  int recoveredValue543 = (recoveredValue542 & 255);
                  byte recoveredValue544 = (byte)(recoveredValue543);
                  recoveredValue1[76] = recoveredValue544;
                  com.spire.presentation.packages.sprrzaa recoveredValue545 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue546 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue545)).spr_u257E__u322C__u20DD_();
                  int recoveredValue547 = (recoveredValue546 >> 8);
                  int recoveredValue548 = (recoveredValue547 & 255);
                  byte recoveredValue549 = (byte)(recoveredValue548);
                  recoveredValue1[77] = recoveredValue549;
                  com.spire.presentation.packages.sprrzaa recoveredValue550 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue551 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue550)).spr_u257E__u322C__u20DD_();
                  int recoveredValue552 = (recoveredValue551 >> 16);
                  int recoveredValue553 = (recoveredValue552 & 255);
                  byte recoveredValue554 = (byte)(recoveredValue553);
                  recoveredValue1[78] = recoveredValue554;
                  com.spire.presentation.packages.sprrzaa recoveredValue555 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue556 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue555)).spr_u257E__u322C__u20DD_();
                  int recoveredValue557 = (recoveredValue556 >> 24);
                  int recoveredValue558 = (recoveredValue557 & 255);
                  byte recoveredValue559 = (byte)(recoveredValue558);
                  recoveredValue1[79] = recoveredValue559;
                  int recoveredValue560 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue561 = (recoveredValue560 & 255);
                  byte recoveredValue562 = (byte)(recoveredValue561);
                  recoveredValue1[116] = recoveredValue562;
                  int recoveredValue563 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue564 = (recoveredValue563 >> 8);
                  int recoveredValue565 = (recoveredValue564 & 255);
                  byte recoveredValue566 = (byte)(recoveredValue565);
                  recoveredValue1[117] = recoveredValue566;
                  int recoveredValue567 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue568 = (recoveredValue567 >> 16);
                  int recoveredValue569 = (recoveredValue568 & 255);
                  byte recoveredValue570 = (byte)(recoveredValue569);
                  recoveredValue1[118] = recoveredValue570;
                  int recoveredValue571 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue572 = (recoveredValue571 >> 24);
                  int recoveredValue573 = (recoveredValue572 & 255);
                  byte recoveredValue574 = (byte)(recoveredValue573);
                  recoveredValue1[119] = recoveredValue574;
                  int recoveredValue575 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue576 = (recoveredValue575 & 255);
                  byte recoveredValue577 = (byte)(recoveredValue576);
                  recoveredValue1[120] = recoveredValue577;
                  int recoveredValue578 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue579 = (recoveredValue578 >> 8);
                  int recoveredValue580 = (recoveredValue579 & 255);
                  byte recoveredValue581 = (byte)(recoveredValue580);
                  recoveredValue1[121] = recoveredValue581;
                  int recoveredValue582 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue583 = (recoveredValue582 >> 16);
                  int recoveredValue584 = (recoveredValue583 & 255);
                  byte recoveredValue585 = (byte)(recoveredValue584);
                  recoveredValue1[122] = recoveredValue585;
                  int recoveredValue586 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue587 = (recoveredValue586 >> 24);
                  int recoveredValue588 = (recoveredValue587 & 255);
                  byte recoveredValue589 = (byte)(recoveredValue588);
                  recoveredValue1[123] = recoveredValue589;
                  return (byte[])(recoveredValue1);
               }
            }
         } else {
            com.spire.presentation.packages.sprrzaa recoveredValue590 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2589__u322C__u20DD_();
            int recoveredValue591 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue590)).spr_u257E__u322C__u20DD_();
            int recoveredValue592 = (recoveredValue591 & 255);
            byte recoveredValue593 = (byte)(recoveredValue592);
            recoveredValue1[68] = recoveredValue593;
            com.spire.presentation.packages.sprrzaa recoveredValue594 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2589__u322C__u20DD_();
            int recoveredValue595 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue594)).spr_u257E__u322C__u20DD_();
            int recoveredValue596 = (recoveredValue595 >> 8);
            int recoveredValue597 = (recoveredValue596 & 255);
            byte recoveredValue598 = (byte)(recoveredValue597);
            recoveredValue1[69] = recoveredValue598;
            com.spire.presentation.packages.sprrzaa recoveredValue599 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2589__u322C__u20DD_();
            int recoveredValue600 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue599)).spr_u257E__u322C__u20DD_();
            int recoveredValue601 = (recoveredValue600 >> 16);
            int recoveredValue602 = (recoveredValue601 & 255);
            byte recoveredValue603 = (byte)(recoveredValue602);
            recoveredValue1[70] = recoveredValue603;
            com.spire.presentation.packages.sprrzaa recoveredValue604 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2589__u322C__u20DD_();
            int recoveredValue605 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue604)).spr_u257E__u322C__u20DD_();
            int recoveredValue606 = (recoveredValue605 >> 24);
            int recoveredValue607 = (recoveredValue606 & 255);
            byte recoveredValue608 = (byte)(recoveredValue607);
            recoveredValue1[71] = recoveredValue608;
            com.spire.presentation.packages.sprrzaa recoveredValue609 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
            if (recoveredValue609 == null) {
               recoveredValue1[72] = (byte)-1;
               recoveredValue1[73] = (byte)-1;
               recoveredValue1[74] = (byte)-1;
               recoveredValue1[75] = (byte)-1;
               com.spire.presentation.packages.sprrzaa recoveredValue610 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
               if (recoveredValue610 == null) {
                  recoveredValue1[76] = (byte)-1;
                  recoveredValue1[77] = (byte)-1;
                  recoveredValue1[78] = (byte)-1;
                  recoveredValue1[79] = (byte)-1;
                  int recoveredValue611 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue612 = (recoveredValue611 & 255);
                  byte recoveredValue613 = (byte)(recoveredValue612);
                  recoveredValue1[116] = recoveredValue613;
                  int recoveredValue614 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue615 = (recoveredValue614 >> 8);
                  int recoveredValue616 = (recoveredValue615 & 255);
                  byte recoveredValue617 = (byte)(recoveredValue616);
                  recoveredValue1[117] = recoveredValue617;
                  int recoveredValue618 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue619 = (recoveredValue618 >> 16);
                  int recoveredValue620 = (recoveredValue619 & 255);
                  byte recoveredValue621 = (byte)(recoveredValue620);
                  recoveredValue1[118] = recoveredValue621;
                  int recoveredValue622 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue623 = (recoveredValue622 >> 24);
                  int recoveredValue624 = (recoveredValue623 & 255);
                  byte recoveredValue625 = (byte)(recoveredValue624);
                  recoveredValue1[119] = recoveredValue625;
                  int recoveredValue626 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue627 = (recoveredValue626 & 255);
                  byte recoveredValue628 = (byte)(recoveredValue627);
                  recoveredValue1[120] = recoveredValue628;
                  int recoveredValue629 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue630 = (recoveredValue629 >> 8);
                  int recoveredValue631 = (recoveredValue630 & 255);
                  byte recoveredValue632 = (byte)(recoveredValue631);
                  recoveredValue1[121] = recoveredValue632;
                  int recoveredValue633 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue634 = (recoveredValue633 >> 16);
                  int recoveredValue635 = (recoveredValue634 & 255);
                  byte recoveredValue636 = (byte)(recoveredValue635);
                  recoveredValue1[122] = recoveredValue636;
                  int recoveredValue637 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue638 = (recoveredValue637 >> 24);
                  int recoveredValue639 = (recoveredValue638 & 255);
                  byte recoveredValue640 = (byte)(recoveredValue639);
                  recoveredValue1[123] = recoveredValue640;
                  return (byte[])(recoveredValue1);
               } else {
                  com.spire.presentation.packages.sprrzaa recoveredValue641 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue642 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue641)).spr_u257E__u322C__u20DD_();
                  int recoveredValue643 = (recoveredValue642 & 255);
                  byte recoveredValue644 = (byte)(recoveredValue643);
                  recoveredValue1[76] = recoveredValue644;
                  com.spire.presentation.packages.sprrzaa recoveredValue645 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue646 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue645)).spr_u257E__u322C__u20DD_();
                  int recoveredValue647 = (recoveredValue646 >> 8);
                  int recoveredValue648 = (recoveredValue647 & 255);
                  byte recoveredValue649 = (byte)(recoveredValue648);
                  recoveredValue1[77] = recoveredValue649;
                  com.spire.presentation.packages.sprrzaa recoveredValue650 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue651 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue650)).spr_u257E__u322C__u20DD_();
                  int recoveredValue652 = (recoveredValue651 >> 16);
                  int recoveredValue653 = (recoveredValue652 & 255);
                  byte recoveredValue654 = (byte)(recoveredValue653);
                  recoveredValue1[78] = recoveredValue654;
                  com.spire.presentation.packages.sprrzaa recoveredValue655 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue656 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue655)).spr_u257E__u322C__u20DD_();
                  int recoveredValue657 = (recoveredValue656 >> 24);
                  int recoveredValue658 = (recoveredValue657 & 255);
                  byte recoveredValue659 = (byte)(recoveredValue658);
                  recoveredValue1[79] = recoveredValue659;
                  int recoveredValue660 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue661 = (recoveredValue660 & 255);
                  byte recoveredValue662 = (byte)(recoveredValue661);
                  recoveredValue1[116] = recoveredValue662;
                  int recoveredValue663 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue664 = (recoveredValue663 >> 8);
                  int recoveredValue665 = (recoveredValue664 & 255);
                  byte recoveredValue666 = (byte)(recoveredValue665);
                  recoveredValue1[117] = recoveredValue666;
                  int recoveredValue667 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue668 = (recoveredValue667 >> 16);
                  int recoveredValue669 = (recoveredValue668 & 255);
                  byte recoveredValue670 = (byte)(recoveredValue669);
                  recoveredValue1[118] = recoveredValue670;
                  int recoveredValue671 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue672 = (recoveredValue671 >> 24);
                  int recoveredValue673 = (recoveredValue672 & 255);
                  byte recoveredValue674 = (byte)(recoveredValue673);
                  recoveredValue1[119] = recoveredValue674;
                  int recoveredValue675 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue676 = (recoveredValue675 & 255);
                  byte recoveredValue677 = (byte)(recoveredValue676);
                  recoveredValue1[120] = recoveredValue677;
                  int recoveredValue678 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue679 = (recoveredValue678 >> 8);
                  int recoveredValue680 = (recoveredValue679 & 255);
                  byte recoveredValue681 = (byte)(recoveredValue680);
                  recoveredValue1[121] = recoveredValue681;
                  int recoveredValue682 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue683 = (recoveredValue682 >> 16);
                  int recoveredValue684 = (recoveredValue683 & 255);
                  byte recoveredValue685 = (byte)(recoveredValue684);
                  recoveredValue1[122] = recoveredValue685;
                  int recoveredValue686 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue687 = (recoveredValue686 >> 24);
                  int recoveredValue688 = (recoveredValue687 & 255);
                  byte recoveredValue689 = (byte)(recoveredValue688);
                  recoveredValue1[123] = recoveredValue689;
                  return (byte[])(recoveredValue1);
               }
            } else {
               com.spire.presentation.packages.sprrzaa recoveredValue690 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
               int recoveredValue691 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue690)).spr_u257E__u322C__u20DD_();
               int recoveredValue692 = (recoveredValue691 & 255);
               byte recoveredValue693 = (byte)(recoveredValue692);
               recoveredValue1[72] = recoveredValue693;
               com.spire.presentation.packages.sprrzaa recoveredValue694 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
               int recoveredValue695 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue694)).spr_u257E__u322C__u20DD_();
               int recoveredValue696 = (recoveredValue695 >> 8);
               int recoveredValue697 = (recoveredValue696 & 255);
               byte recoveredValue698 = (byte)(recoveredValue697);
               recoveredValue1[73] = recoveredValue698;
               com.spire.presentation.packages.sprrzaa recoveredValue699 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
               int recoveredValue700 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue699)).spr_u257E__u322C__u20DD_();
               int recoveredValue701 = (recoveredValue700 >> 16);
               int recoveredValue702 = (recoveredValue701 & 255);
               byte recoveredValue703 = (byte)(recoveredValue702);
               recoveredValue1[74] = recoveredValue703;
               com.spire.presentation.packages.sprrzaa recoveredValue704 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
               int recoveredValue705 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue704)).spr_u257E__u322C__u20DD_();
               int recoveredValue706 = (recoveredValue705 >> 24);
               int recoveredValue707 = (recoveredValue706 & 255);
               byte recoveredValue708 = (byte)(recoveredValue707);
               recoveredValue1[75] = recoveredValue708;
               com.spire.presentation.packages.sprrzaa recoveredValue709 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
               if (recoveredValue709 == null) {
                  recoveredValue1[76] = (byte)-1;
                  recoveredValue1[77] = (byte)-1;
                  recoveredValue1[78] = (byte)-1;
                  recoveredValue1[79] = (byte)-1;
                  int recoveredValue710 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue711 = (recoveredValue710 & 255);
                  byte recoveredValue712 = (byte)(recoveredValue711);
                  recoveredValue1[116] = recoveredValue712;
                  int recoveredValue713 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue714 = (recoveredValue713 >> 8);
                  int recoveredValue715 = (recoveredValue714 & 255);
                  byte recoveredValue716 = (byte)(recoveredValue715);
                  recoveredValue1[117] = recoveredValue716;
                  int recoveredValue717 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue718 = (recoveredValue717 >> 16);
                  int recoveredValue719 = (recoveredValue718 & 255);
                  byte recoveredValue720 = (byte)(recoveredValue719);
                  recoveredValue1[118] = recoveredValue720;
                  int recoveredValue721 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue722 = (recoveredValue721 >> 24);
                  int recoveredValue723 = (recoveredValue722 & 255);
                  byte recoveredValue724 = (byte)(recoveredValue723);
                  recoveredValue1[119] = recoveredValue724;
                  int recoveredValue725 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue726 = (recoveredValue725 & 255);
                  byte recoveredValue727 = (byte)(recoveredValue726);
                  recoveredValue1[120] = recoveredValue727;
                  int recoveredValue728 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue729 = (recoveredValue728 >> 8);
                  int recoveredValue730 = (recoveredValue729 & 255);
                  byte recoveredValue731 = (byte)(recoveredValue730);
                  recoveredValue1[121] = recoveredValue731;
                  int recoveredValue732 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue733 = (recoveredValue732 >> 16);
                  int recoveredValue734 = (recoveredValue733 & 255);
                  byte recoveredValue735 = (byte)(recoveredValue734);
                  recoveredValue1[122] = recoveredValue735;
                  int recoveredValue736 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue737 = (recoveredValue736 >> 24);
                  int recoveredValue738 = (recoveredValue737 & 255);
                  byte recoveredValue739 = (byte)(recoveredValue738);
                  recoveredValue1[123] = recoveredValue739;
                  return (byte[])(recoveredValue1);
               } else {
                  com.spire.presentation.packages.sprrzaa recoveredValue740 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue741 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue740)).spr_u257E__u322C__u20DD_();
                  int recoveredValue742 = (recoveredValue741 & 255);
                  byte recoveredValue743 = (byte)(recoveredValue742);
                  recoveredValue1[76] = recoveredValue743;
                  com.spire.presentation.packages.sprrzaa recoveredValue744 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue745 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue744)).spr_u257E__u322C__u20DD_();
                  int recoveredValue746 = (recoveredValue745 >> 8);
                  int recoveredValue747 = (recoveredValue746 & 255);
                  byte recoveredValue748 = (byte)(recoveredValue747);
                  recoveredValue1[77] = recoveredValue748;
                  com.spire.presentation.packages.sprrzaa recoveredValue749 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue750 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue749)).spr_u257E__u322C__u20DD_();
                  int recoveredValue751 = (recoveredValue750 >> 16);
                  int recoveredValue752 = (recoveredValue751 & 255);
                  byte recoveredValue753 = (byte)(recoveredValue752);
                  recoveredValue1[78] = recoveredValue753;
                  com.spire.presentation.packages.sprrzaa recoveredValue754 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2536__u322F__u20E0_();
                  int recoveredValue755 = ((com.spire.presentation.packages.sprrzaa)(recoveredValue754)).spr_u257E__u322C__u20DD_();
                  int recoveredValue756 = (recoveredValue755 >> 24);
                  int recoveredValue757 = (recoveredValue756 & 255);
                  byte recoveredValue758 = (byte)(recoveredValue757);
                  recoveredValue1[79] = recoveredValue758;
                  int recoveredValue759 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue760 = (recoveredValue759 & 255);
                  byte recoveredValue761 = (byte)(recoveredValue760);
                  recoveredValue1[116] = recoveredValue761;
                  int recoveredValue762 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue763 = (recoveredValue762 >> 8);
                  int recoveredValue764 = (recoveredValue763 & 255);
                  byte recoveredValue765 = (byte)(recoveredValue764);
                  recoveredValue1[117] = recoveredValue765;
                  int recoveredValue766 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue767 = (recoveredValue766 >> 16);
                  int recoveredValue768 = (recoveredValue767 & 255);
                  byte recoveredValue769 = (byte)(recoveredValue768);
                  recoveredValue1[118] = recoveredValue769;
                  int recoveredValue770 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2339__u2543_();
                  int recoveredValue771 = (recoveredValue770 >> 24);
                  int recoveredValue772 = (recoveredValue771 & 255);
                  byte recoveredValue773 = (byte)(recoveredValue772);
                  recoveredValue1[119] = recoveredValue773;
                  int recoveredValue774 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue775 = (recoveredValue774 & 255);
                  byte recoveredValue776 = (byte)(recoveredValue775);
                  recoveredValue1[120] = recoveredValue776;
                  int recoveredValue777 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue778 = (recoveredValue777 >> 8);
                  int recoveredValue779 = (recoveredValue778 & 255);
                  byte recoveredValue780 = (byte)(recoveredValue779);
                  recoveredValue1[121] = recoveredValue780;
                  int recoveredValue781 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue782 = (recoveredValue781 >> 16);
                  int recoveredValue783 = (recoveredValue782 & 255);
                  byte recoveredValue784 = (byte)(recoveredValue783);
                  recoveredValue1[122] = recoveredValue784;
                  int recoveredValue785 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2535__u322F__u20E0_();
                  int recoveredValue786 = (recoveredValue785 >> 24);
                  int recoveredValue787 = (recoveredValue786 & 255);
                  byte recoveredValue788 = (byte)(recoveredValue787);
                  recoveredValue1[123] = recoveredValue788;
                  return (byte[])(recoveredValue1);
               }
            }
         }
      }
   }

   private int spr_u2511__u322C__u20DD_(byte[] arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(arg0), (int)(120));
      return (int)(recoveredValue0);
   }

   private int spr_u233C__u322C__u20DD_(byte[] arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(arg0), (int)(116));
      return (int)(recoveredValue0);
   }

   private java.lang.String spr_u2530__u322C__u20DD_(byte[] arg0) {
      byte recoveredValue0 = arg0[64];
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprfkha recoveredValue4 = new com.spire.presentation.packages.sprfkha();
      int recoveredValue5 = (recoveredValue2 - 2);
      java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprfkha)(recoveredValue4)).spr_u252C__u215B_((byte[])(arg0), (int)(0), (int)(recoveredValue5));
      return (java.lang.String)(recoveredValue6);
   }

   private com.spire.presentation.packages.sprrzaa spr_u2247__u322C__u20DD_(com.spire.presentation.packages.sprwvn arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
      if (recoveredValue0 != 0) {
         int recoveredValue1 = 0;
         int recoveredValue2 = (int)(recoveredValue1);
         int recoveredValue3 = (int)(0);
         looprecoveredValue4: while (true) {
            int recoveredValue5 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
            if (recoveredValue3 >= recoveredValue5) {
               java.lang.Object recoveredValue6 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(0));
               com.spire.presentation.packages.sprrzaa recoveredValue7 = (com.spire.presentation.packages.sprrzaa)(recoveredValue6);
               com.spire.presentation.packages.sprrzaa recoveredValue8 = recoveredValue7;
               int recoveredValue9 = 1;
               int recoveredValue10 = (int)(recoveredValue9);
               int recoveredValue11 = (int)(1);
               looprecoveredValue12: while (true) {
                  int recoveredValue13 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                  if (recoveredValue11 >= recoveredValue13) {
                     return (com.spire.presentation.packages.sprrzaa)(recoveredValue8);
                  } else {
                     int recoveredValue14 = recoveredValue10 + (1);
                     java.lang.Object recoveredValue15 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue10));
                     com.spire.presentation.packages.sprrzaa recoveredValue16 = (com.spire.presentation.packages.sprrzaa)(recoveredValue15);
                     this.spr_u2521__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(recoveredValue8), (com.spire.presentation.packages.sprrzaa)(recoveredValue16));
                     int recoveredValue17 = (int)(recoveredValue14);
                     int recoveredValue18 = (int)(recoveredValue14);
                     recoveredValue10 = recoveredValue17;
                     recoveredValue11 = recoveredValue18;
                     continue looprecoveredValue12;
                  }
               }
            } else {
               java.lang.Object recoveredValue19 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue2));
               com.spire.presentation.packages.sprrzaa recoveredValue20 = (com.spire.presentation.packages.sprrzaa)(recoveredValue19);
               com.spire.presentation.packages.sprrzaa recoveredValue21 = recoveredValue20;
               int recoveredValue22 = recoveredValue2 + (1);
               ((com.spire.presentation.packages.sprrzaa)(recoveredValue21)).spr_u2504__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(null));
               ((com.spire.presentation.packages.sprrzaa)(recoveredValue21)).spr_u252C__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(null));
               ((com.spire.presentation.packages.sprrzaa)(recoveredValue21)).spr_u2153__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(null));
               int recoveredValue23 = (int)(recoveredValue22);
               int recoveredValue24 = (int)(recoveredValue22);
               recoveredValue2 = recoveredValue23;
               recoveredValue3 = recoveredValue24;
               continue looprecoveredValue4;
            }
         }
      } else {
         return (com.spire.presentation.packages.sprrzaa)(null);
      }
   }

   private com.spire.presentation.packages.sprrzaa spr_u322D__u20DF__u322C__u20DD_(byte[] arg0, com.spire.presentation.packages.sprsaba arg1) {
      com.spire.presentation.packages.sprvfba recoveredValue0 = this.spr_u2539__u322C__u20DD_((byte[])(arg0));
      com.spire.presentation.packages.sprvfba recoveredValue1 = recoveredValue0;
      int recoveredValue2 = this.spr_u258B__u322C__u20DD_((byte[])(arg0));
      com.spire.presentation.packages.sprwvn recoveredValue3 = this.spr_u2243__u322C__u20DD_((int)(recoveredValue2), (com.spire.presentation.packages.sprsaba)(arg1));
      com.spire.presentation.packages.sprwvn recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = ((com.spire.presentation.packages.sprwvn)(recoveredValue4)).size();
         if (recoveredValue7 >= recoveredValue9) {
            return (com.spire.presentation.packages.sprrzaa)(recoveredValue1);
         } else {
            java.lang.Object recoveredValue10 = ((com.spire.presentation.packages.sprwvn)(recoveredValue4)).get((int)(recoveredValue6));
            byte[] recoveredValue11 = (byte[])(recoveredValue10);
            byte[] recoveredValue12 = (byte[])(recoveredValue11);
            byte[] recoveredValue13 = recoveredValue12;
            byte recoveredValue14 = this.spr_u2531__u322C__u20DD_((byte[])(recoveredValue13));
            byte recoveredValue15 = recoveredValue14;
            if (recoveredValue14 == 1) {
               com.spire.presentation.packages.sprrzaa recoveredValue16 = this.spr_u322D__u20DF__u322C__u20DD_((byte[])(recoveredValue13), (com.spire.presentation.packages.sprsaba)(arg1));
               boolean recoveredValue17 = ((com.spire.presentation.packages.sprvfba)(recoveredValue1)).spr_u2515__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(recoveredValue16));
               int recoveredValue18 = recoveredValue6 + (1);
               int recoveredValue19 = (int)(recoveredValue18);
               int recoveredValue20 = (int)(recoveredValue18);
               recoveredValue6 = recoveredValue19;
               recoveredValue7 = recoveredValue20;
               continue looprecoveredValue8;
            } else {
               if (recoveredValue15 != 5) {
                  com.spire.presentation.packages.sprsaba recoveredValue21 = this.spr_u233B__u322F__u20E0_((byte[])(recoveredValue13));
                  boolean recoveredValue22 = ((com.spire.presentation.packages.sprvfba)(recoveredValue1)).spr_u2515__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(recoveredValue21));
                  int recoveredValue23 = recoveredValue6 + (1);
                  int recoveredValue24 = (int)(recoveredValue23);
                  int recoveredValue25 = (int)(recoveredValue23);
                  recoveredValue6 = recoveredValue24;
                  recoveredValue7 = recoveredValue25;
                  continue looprecoveredValue8;
               } else {
                  com.spire.presentation.packages.sprrzaa recoveredValue26 = this.spr_u322D__u20DF__u322C__u20DD_((byte[])(recoveredValue13), (com.spire.presentation.packages.sprsaba)(arg1));
                  boolean recoveredValue27 = ((com.spire.presentation.packages.sprvfba)(recoveredValue1)).spr_u2515__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(recoveredValue26));
                  int recoveredValue28 = recoveredValue6 + (1);
                  int recoveredValue29 = (int)(recoveredValue28);
                  int recoveredValue30 = (int)(recoveredValue28);
                  recoveredValue6 = recoveredValue29;
                  recoveredValue7 = recoveredValue30;
                  continue looprecoveredValue8;
               }
            }
         }
      }
   }

   private int spr_u258B__u322C__u20DD_(byte[] arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(arg0), (int)(76));
      return (int)(recoveredValue0);
   }

   private void spr_u2521__u322C__u20DD_(com.spire.presentation.packages.sprrzaa arg0, com.spire.presentation.packages.sprrzaa arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2595__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(arg1));
      if (recoveredValue0 <= 0) {
         com.spire.presentation.packages.sprrzaa recoveredValue1 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
         if (recoveredValue1 == null) {
            ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2153__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(arg1));
            return;
         } else {
            com.spire.presentation.packages.sprrzaa recoveredValue2 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2502__u322C__u20DD_();
            this.spr_u2521__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(recoveredValue2), (com.spire.presentation.packages.sprrzaa)(arg1));
            return;
         }
      } else {
         com.spire.presentation.packages.sprrzaa recoveredValue3 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2589__u322C__u20DD_();
         if (recoveredValue3 == null) {
            ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u252C__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(arg1));
            return;
         } else {
            com.spire.presentation.packages.sprrzaa recoveredValue4 = ((com.spire.presentation.packages.sprrzaa)(arg0)).spr_u2589__u322C__u20DD_();
            this.spr_u2521__u322C__u20DD_((com.spire.presentation.packages.sprrzaa)(recoveredValue4), (com.spire.presentation.packages.sprrzaa)(arg1));
            return;
         }
      }
   }

   private com.spire.presentation.packages.sprsaba spr_u233B__u322F__u20E0_(byte[] arg0) {
      com.spire.presentation.packages.sprpea recoveredValue0 = ((com.spire.presentation.packages.sprufba)(this)).spr_u2019_;
      com.spire.presentation.packages.spruiba recoveredValue1 = ((com.spire.presentation.packages.sprpea)(recoveredValue0)).spr_u2530__u2122_();
      com.spire.presentation.packages.spruiba recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprsaba recoveredValue5 = new com.spire.presentation.packages.sprsaba((int)((this.spr_u2511__u322C__u20DD_((byte[])(arg0)))));
      com.spire.presentation.packages.sprsaba recoveredValue6 = recoveredValue5;
      int recoveredValue7 = this.spr_u233C__u322C__u20DD_((byte[])(arg0));
      ((com.spire.presentation.packages.sprsaba)(recoveredValue6)).spr_u250C__u322F__u20E0_((int)(recoveredValue7));
      java.lang.String recoveredValue8 = this.spr_u2530__u322C__u20DD_((byte[])(arg0));
      ((com.spire.presentation.packages.sprsaba)(recoveredValue6)).spr_u251D__u322C__u20DD_((java.lang.String)(recoveredValue8));
      int recoveredValue9 = this.spr_u2511__u322C__u20DD_((byte[])(arg0));
      ((com.spire.presentation.packages.sprsaba)(recoveredValue6)).spr_u253E__u2587_((int)(recoveredValue9));
      int recoveredValue10 = ((com.spire.presentation.packages.sprsaba)(recoveredValue6)).spr_u2535__u322F__u20E0_();
      long recoveredValue11 = (long)(recoveredValue10);
      long recoveredValue12 = ((com.spire.presentation.packages.spruiba)(recoveredValue2)).spr_u2545__u322C__u20DD_();
      int recoveredValue13 = (recoveredValue11 > recoveredValue12 ? 1 : recoveredValue11 == recoveredValue12 ? 0 : -1);
      if (recoveredValue13 < 0) {
         return (com.spire.presentation.packages.sprsaba)(recoveredValue6);
      } else {
         return (com.spire.presentation.packages.sprsaba)(recoveredValue6);
      }
   }

   private com.spire.presentation.packages.sprwvn spr_u2243__u322C__u20DD_(int arg0, com.spire.presentation.packages.sprsaba arg1) {
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn((int)(1));
      com.spire.presentation.packages.sprwvn recoveredValue2 = recoveredValue1;
      if (arg0 >= 0) {
         byte[] recoveredValue3 = this.spr_u21A0__u322F__u20E0_((int)(arg0), (com.spire.presentation.packages.sprsaba)(arg1));
         byte[] recoveredValue4 = recoveredValue3;
         int recoveredValue5 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue4));
         int recoveredValue6 = this.spr_u2446__u322C__u20DD_((byte[])(recoveredValue4));
         int recoveredValue7 = recoveredValue6;
         int recoveredValue8 = this.spr_u2030__u322F__u20E0_((byte[])(recoveredValue4));
         int recoveredValue9 = recoveredValue8;
         if (recoveredValue7 <= -1) {
            if (recoveredValue9 <= -1) {
               return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue10 = this.spr_u2243__u322C__u20DD_((int)(recoveredValue9), (com.spire.presentation.packages.sprsaba)(arg1));
               ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).spr_u233A__u2510_((com.spire.presentation.packages.sprww)(recoveredValue10));
               return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
            }
         } else {
            com.spire.presentation.packages.sprwvn recoveredValue11 = this.spr_u2243__u322C__u20DD_((int)(recoveredValue7), (com.spire.presentation.packages.sprsaba)(arg1));
            ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).spr_u233A__u2510_((com.spire.presentation.packages.sprww)(recoveredValue11));
            if (recoveredValue9 <= -1) {
               return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue12 = this.spr_u2243__u322C__u20DD_((int)(recoveredValue9), (com.spire.presentation.packages.sprsaba)(arg1));
               ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).spr_u233A__u2510_((com.spire.presentation.packages.sprww)(recoveredValue12));
               return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
            }
         }
      } else {
         return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
      }
   }

   private byte spr_u2531__u322C__u20DD_(byte[] arg0) {
      byte recoveredValue0 = arg0[66];
      return (byte)(recoveredValue0);
   }

   private int spr_u2030__u322F__u20E0_(byte[] arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(arg0), (int)(72));
      return (int)(recoveredValue0);
   }

   private int spr_u2446__u322C__u20DD_(byte[] arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(arg0), (int)(68));
      return (int)(recoveredValue0);
   }
}
