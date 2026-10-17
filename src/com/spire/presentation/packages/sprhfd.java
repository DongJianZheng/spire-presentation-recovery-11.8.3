package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigInteger;

public class sprhfd {
   public byte[] spr_u2021_;
   public spruc spr_u2022_;
   public sprt spr_u00AE_;
   public sprbmd spr_u00A9_;
   public sprxdd spr_u2019_;
   public sprt spr_u00B6_;
   public sprzf spr_u201C_;
   public boolean spr_u2018_;
   public sprib spr_u2020_;
   private sprpi spr_u2026_;
   private sprejd spr_u203C_;
   public byte[] spr_u201D_;
   private byte[] spr_u2031_;

   public void spr_u2593__uFE3C_/* $VF was: spr▓︼ */(sprhgb sprhgb, sprt sprt, sprejd sprejd) {
      this.spr_u2018_ = true;
      this.spr_u00B6_ = sprhgb;
      this.spr_u203C_ = sprejd;
      this.spr_u2581__uFE3B_/* $VF was: spr▁︻ */(sprt);
   }

      public void spr_u2536__uFE3C_(boolean arg0, com.spire.presentation.packages.sprt arg1, com.spire.presentation.packages.sprt arg2, com.spire.presentation.packages.sprt arg3) {
      ((com.spire.presentation.packages.sprhfd)(this)).spr_u2018_ = arg0;
      ((com.spire.presentation.packages.sprhfd)(this)).spr_u00AE_ = arg1;
      ((com.spire.presentation.packages.sprhfd)(this)).spr_u00B6_ = arg2;
      byte[] recoveredValue0 = new byte[0];
      ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_ = recoveredValue0;
      this.spr_u2581__uFE3B_((com.spire.presentation.packages.sprt)(arg3));
      return;
   }


   public sprxdd spr_u2531_/* $VF was: spr┱ */() {
      return this.spr_u2019_;
   }

   public byte[] spr_u250A_/* $VF was: spr┊ */(byte[] abyte, int i, int j) throws sprpjd {
      sprhfd sprhfd;
      label36: {
         if (this.spr_u2018_) {
            if (this.spr_u203C_ != null) {
               sprhfd = this;
               sprond sprond;
               this.spr_u00AE_ = (sprond = this.spr_u203C_.spr_u2023_/* $VF was: spr‣ */()).spr_u2542__u21A1_/* $VF was: spr╂↡ */().spr_u252B_/* $VF was: spr┫ */();
               this.spr_u2021_ = sprond.spr_u3020__u21A1_/* $VF was: spr〠↡ */();
               break label36;
            }
         } else if (this.spr_u2026_ != null) {
            ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte, i, j);

            try {
               this.spr_u00B6_ = this.spr_u2026_.spr_u2328__uFEFF__u2014_/* $VF was: spr⌨﻿— */(bytearrayinputstream);
            } catch (IOException ioexception) {
               throw new sprpjd(
                  new StringBuilder()
                     .insert(
                        0,
                        sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "H\u0003\\\u000fQ\b\u001d\u0019RMO\b^\u0002K\bOMX\u001dU\bP\bO\fQMM\u0018_\u0001T\u000e\u001d\u0006X\u0014\u0007M"
                        )
                     )
                     .append(ioexception.getMessage())
                     .toString(),
                  ioexception
               );
            }

            int k = j - bytearrayinputstream.available();
            this.spr_u2021_ = sprzra.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, i, i + k);
         }

         sprhfd = this;
      }

      sprhfd.spr_u201C_.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(this.spr_u00AE_);
      BigInteger biginteger = this.spr_u201C_.spr_u253C__uFEFF__u2014_/* $VF was: spr┼﻿— */(this.spr_u00B6_);
      byte[] abyte2 = sprvpa.spr_u2517__u201D_/* $VF was: spr┗” */(this.spr_u201C_.spr_u2588_/* $VF was: spr█ */(), biginteger);
      byte[] abyte1;
      if (this.spr_u2021_.length != 0) {
         byte[] abyte3 = new byte[this.spr_u2021_.length + abyte2.length];
         boolean flag = true;
         abyte1 = abyte3;
         System.arraycopy(this.spr_u2021_, 0, abyte1, 0, this.spr_u2021_.length);
         System.arraycopy(abyte2, 0, abyte1, this.spr_u2021_.length, abyte2.length);
      } else {
         abyte1 = abyte2;
      }

      sprxed sprxed = new sprxed(abyte1, this.spr_u00A9_.spr_u2527__u2030_/* $VF was: spr┧‰ */());
      this.spr_u2020_.spr_u222D__uFEFF__u2014_/* $VF was: spr∭﻿— */(sprxed);
      return this.spr_u2018_ ? this.spr_u203C__u06E9_/* $VF was: spr‼۩ */(abyte, i, j) : this.spr_u2120__uFE3B_/* $VF was: spr℠︻ */(abyte, i, j);
   }

   public sprhfd(sprzf sprzf, sprib sprib, spruc spruc) {
      this.spr_u201C_ = sprzf;
      this.spr_u2020_ = sprib;
      this.spr_u2022_ = spruc;
      byte[] abyte = new byte[spruc.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u2019_ = null;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 5;
      int k1 = (3 ^ 5) << 4 ^ 4 << 1;
      int l1 = 5 << 3 ^ 4;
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

   public void spr_u3028__uFE3C_/* $VF was: spr〨︼ */(sprhgb sprhgb, sprt sprt, sprpi sprpi) {
      this.spr_u2018_ = false;
      this.spr_u00AE_ = sprhgb;
      this.spr_u2026_ = sprpi;
      this.spr_u2581__uFE3B_/* $VF was: spr▁︻ */(sprt);
   }

   public spruc spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2022_;
   }

   public sprhfd(sprzf sprzf, sprib sprib, spruc spruc, sprxdd sprxdd) {
      this.spr_u201C_ = sprzf;
      this.spr_u2020_ = sprib;
      this.spr_u2022_ = spruc;
      byte[] abyte = new byte[spruc.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u2019_ = sprxdd;
   }

   private void spr_u2581__uFE3B_(sprt arg0) {
      if (arg0 instanceof sprnjd) {
         this.spr_u2031_ = ((sprnjd)arg0).spr_u252A_();
         this.spr_u00A9_ = (sprbmd)((sprnjd)arg0).spr_u25D1_();
      } else {
         this.spr_u2031_ = null;
         this.spr_u00A9_ = (sprbmd)arg0;
      }
   }

   private byte[] spr_u2120__uFE3B_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprpjd {
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = null;
      java.lang.Object recoveredValue2 = null;
      java.lang.Object recoveredValue3 = null;
      com.spire.presentation.packages.sprbmd recoveredValue4 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u00A9_;
      int recoveredValue5 = ((com.spire.presentation.packages.sprbmd)(recoveredValue4)).spr_u2506__u2031_();
      int recoveredValue6 = (recoveredValue5 / 8);
      if (!(arg2 > recoveredValue6)) {
         com.spire.presentation.packages.sprpjd recoveredValue10 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprnhl.spr_u2156__u201C_((java.lang.String)(("\u0015}7\u007f-pyw?80v)m-84m*lyz<8>j<y-}+8-p8vyl1}yU\u0018["))))));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.sprxdd recoveredValue11 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2019_;
      if (recoveredValue11 != null) {
         com.spire.presentation.packages.sprbmd recoveredValue12 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u00A9_;
         com.spire.presentation.packages.sprxcd recoveredValue13 = (com.spire.presentation.packages.sprxcd)((java.lang.Object)(recoveredValue12));
         int recoveredValue14 = ((com.spire.presentation.packages.sprxcd)(recoveredValue13)).spr_u2539__u2030_();
         int recoveredValue15 = (recoveredValue14 / 8);
         byte[] recoveredValue16 = new byte[recoveredValue15];
         byte[] recoveredValue17 = recoveredValue16;
         com.spire.presentation.packages.sprbmd recoveredValue18 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u00A9_;
         int recoveredValue19 = ((com.spire.presentation.packages.sprbmd)(recoveredValue18)).spr_u2506__u2031_();
         int recoveredValue20 = (recoveredValue19 / 8);
         byte[] recoveredValue21 = new byte[recoveredValue20];
         byte[] recoveredValue22 = recoveredValue21;
         int recoveredValue23 = recoveredValue17.length;
         int recoveredValue24 = recoveredValue22.length;
         int recoveredValue25 = (recoveredValue23 + recoveredValue24);
         byte[] recoveredValue26 = new byte[recoveredValue25];
         byte[] recoveredValue27 = recoveredValue26;
         com.spire.presentation.packages.sprib recoveredValue28 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2020_;
         int recoveredValue29 = recoveredValue27.length;
         int recoveredValue30 = ((com.spire.presentation.packages.sprib)(recoveredValue28)).spr_u2507__uFEFF__u2014_((byte[])(recoveredValue27), (int)(0), (int)(recoveredValue29));
         int recoveredValue31 = recoveredValue17.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue27), (int)(0), (java.lang.Object)(recoveredValue17), (int)(0), (int)(recoveredValue31));
         int recoveredValue32 = recoveredValue17.length;
         int recoveredValue33 = recoveredValue22.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue27), (int)(recoveredValue32), (java.lang.Object)(recoveredValue22), (int)(0), (int)(recoveredValue33));
         byte[] recoveredValue34 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2031_;
         if (recoveredValue34 == null) {
            com.spire.presentation.packages.sprxdd recoveredValue35 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2019_;
            com.spire.presentation.packages.sprnld recoveredValue37 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue17));
            ((com.spire.presentation.packages.sprxdd)(recoveredValue35)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue37));
            com.spire.presentation.packages.sprxdd recoveredValue38 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2019_;
            byte[] recoveredValue39 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
            int recoveredValue40 = recoveredValue39.length;
            int recoveredValue41 = (arg2 - recoveredValue40);
            com.spire.presentation.packages.spruc recoveredValue42 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
            int recoveredValue43 = ((com.spire.presentation.packages.spruc)(recoveredValue42)).spr_u2542__uFEFF__u2014_();
            int recoveredValue44 = (recoveredValue41 - recoveredValue43);
            int recoveredValue45 = ((com.spire.presentation.packages.sprxdd)(recoveredValue38)).spr_u2584__uFEFF__u2014_((int)(recoveredValue44));
            byte[] recoveredValue46 = new byte[recoveredValue45];
            byte[] recoveredValue47 = recoveredValue46;
            com.spire.presentation.packages.sprxdd recoveredValue48 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2019_;
            byte[] recoveredValue49 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
            int recoveredValue50 = recoveredValue49.length;
            int recoveredValue51 = (arg1 + recoveredValue50);
            byte[] recoveredValue52 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
            int recoveredValue53 = recoveredValue52.length;
            int recoveredValue54 = (arg2 - recoveredValue53);
            com.spire.presentation.packages.spruc recoveredValue55 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
            int recoveredValue56 = ((com.spire.presentation.packages.spruc)(recoveredValue55)).spr_u2542__uFEFF__u2014_();
            int recoveredValue57 = (recoveredValue54 - recoveredValue56);
            int recoveredValue58 = ((com.spire.presentation.packages.sprxdd)(recoveredValue48)).spr_u257E__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue51), (int)(recoveredValue57), (byte[])(recoveredValue47), (int)(0));
            int recoveredValue59 = recoveredValue58;
            com.spire.presentation.packages.sprxdd recoveredValue60 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2019_;
            int recoveredValue61 = ((com.spire.presentation.packages.sprxdd)(recoveredValue60)).spr_u257E_((byte[])(recoveredValue47), (int)(recoveredValue59));
            int recoveredValue62 = (recoveredValue59 + recoveredValue61);
            int recoveredValue63 = recoveredValue62;
            com.spire.presentation.packages.sprbmd recoveredValue64 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u00A9_;
            byte[] recoveredValue65 = ((com.spire.presentation.packages.sprbmd)(recoveredValue64)).spr_u2529__u2030_();
            byte[] recoveredValue66 = recoveredValue65;
            byte[] recoveredValue67 = new byte[4];
            byte[] recoveredValue68 = recoveredValue67;
            byte[] recoveredValue69 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
            int recoveredValue70 = recoveredValue69.length;
            if (recoveredValue70 == 0) {
               int recoveredValue71 = (arg1 + arg2);
               int recoveredValue72 = recoveredValue71;
               com.spire.presentation.packages.spruc recoveredValue73 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
               int recoveredValue74 = ((com.spire.presentation.packages.spruc)(recoveredValue73)).spr_u2542__uFEFF__u2014_();
               int recoveredValue75 = (recoveredValue72 - recoveredValue74);
               byte[] recoveredValue76 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue75), (int)(recoveredValue72));
               byte[] recoveredValue77 = recoveredValue76;
               int recoveredValue78 = recoveredValue76.length;
               byte[] recoveredValue79 = new byte[recoveredValue78];
               byte[] recoveredValue80 = recoveredValue79;
               com.spire.presentation.packages.spruc recoveredValue81 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
               com.spire.presentation.packages.sprnld recoveredValue83 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue22));
               ((com.spire.presentation.packages.spruc)(recoveredValue81)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue83));
               com.spire.presentation.packages.spruc recoveredValue84 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
               byte[] recoveredValue85 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
               int recoveredValue86 = recoveredValue85.length;
               int recoveredValue87 = (arg1 + recoveredValue86);
               byte[] recoveredValue88 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
               int recoveredValue89 = recoveredValue88.length;
               int recoveredValue90 = (arg2 - recoveredValue89);
               int recoveredValue91 = recoveredValue80.length;
               int recoveredValue92 = (recoveredValue90 - recoveredValue91);
               ((com.spire.presentation.packages.spruc)(recoveredValue84)).spr_u2449_((byte[])(arg0), (int)(recoveredValue87), (int)(recoveredValue92));
               if (recoveredValue66 == null) {
                  byte[] recoveredValue93 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                  int recoveredValue94 = recoveredValue93.length;
                  if (recoveredValue94 == 0) {
                     com.spire.presentation.packages.spruc recoveredValue95 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue96 = ((com.spire.presentation.packages.spruc)(recoveredValue95)).spr_u257E_((byte[])(recoveredValue80), (int)(0));
                     boolean recoveredValue97 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue77), (byte[])(recoveredValue80));
                     if (!((recoveredValue97 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprpjd recoveredValue101 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                        throw recoveredValue101;
                     }
                     byte[] recoveredValue102 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue63));
                     return (byte[])(recoveredValue102);
                  } else {
                     com.spire.presentation.packages.spruc recoveredValue103 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue104 = recoveredValue68.length;
                     ((com.spire.presentation.packages.spruc)(recoveredValue103)).spr_u2449_((byte[])(recoveredValue68), (int)(0), (int)(recoveredValue104));
                     com.spire.presentation.packages.spruc recoveredValue105 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue106 = ((com.spire.presentation.packages.spruc)(recoveredValue105)).spr_u257E_((byte[])(recoveredValue80), (int)(0));
                     boolean recoveredValue107 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue77), (byte[])(recoveredValue80));
                     if (!((recoveredValue107 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprpjd recoveredValue111 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                        throw recoveredValue111;
                     }
                     byte[] recoveredValue112 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue63));
                     return (byte[])(recoveredValue112);
                  }
               } else {
                  com.spire.presentation.packages.spruc recoveredValue113 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                  int recoveredValue114 = recoveredValue66.length;
                  ((com.spire.presentation.packages.spruc)(recoveredValue113)).spr_u2449_((byte[])(recoveredValue66), (int)(0), (int)(recoveredValue114));
                  byte[] recoveredValue115 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                  int recoveredValue116 = recoveredValue115.length;
                  if (recoveredValue116 == 0) {
                     com.spire.presentation.packages.spruc recoveredValue117 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue118 = ((com.spire.presentation.packages.spruc)(recoveredValue117)).spr_u257E_((byte[])(recoveredValue80), (int)(0));
                     boolean recoveredValue119 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue77), (byte[])(recoveredValue80));
                     if (!((recoveredValue119 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprpjd recoveredValue123 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                        throw recoveredValue123;
                     }
                     byte[] recoveredValue124 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue63));
                     return (byte[])(recoveredValue124);
                  } else {
                     com.spire.presentation.packages.spruc recoveredValue125 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue126 = recoveredValue68.length;
                     ((com.spire.presentation.packages.spruc)(recoveredValue125)).spr_u2449_((byte[])(recoveredValue68), (int)(0), (int)(recoveredValue126));
                     com.spire.presentation.packages.spruc recoveredValue127 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue128 = ((com.spire.presentation.packages.spruc)(recoveredValue127)).spr_u257E_((byte[])(recoveredValue80), (int)(0));
                     boolean recoveredValue129 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue77), (byte[])(recoveredValue80));
                     if (!((recoveredValue129 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprpjd recoveredValue133 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                        throw recoveredValue133;
                     }
                     byte[] recoveredValue134 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue63));
                     return (byte[])(recoveredValue134);
                  }
               }
            } else {
               if (recoveredValue66 == null) {
                  int recoveredValue135 = (arg1 + arg2);
                  int recoveredValue136 = recoveredValue135;
                  com.spire.presentation.packages.spruc recoveredValue137 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                  int recoveredValue138 = ((com.spire.presentation.packages.spruc)(recoveredValue137)).spr_u2542__uFEFF__u2014_();
                  int recoveredValue139 = (recoveredValue136 - recoveredValue138);
                  byte[] recoveredValue140 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue139), (int)(recoveredValue136));
                  byte[] recoveredValue141 = recoveredValue140;
                  int recoveredValue142 = recoveredValue140.length;
                  byte[] recoveredValue143 = new byte[recoveredValue142];
                  byte[] recoveredValue144 = recoveredValue143;
                  com.spire.presentation.packages.spruc recoveredValue145 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                  com.spire.presentation.packages.sprnld recoveredValue147 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue22));
                  ((com.spire.presentation.packages.spruc)(recoveredValue145)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue147));
                  com.spire.presentation.packages.spruc recoveredValue148 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                  byte[] recoveredValue149 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                  int recoveredValue150 = recoveredValue149.length;
                  int recoveredValue151 = (arg1 + recoveredValue150);
                  byte[] recoveredValue152 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                  int recoveredValue153 = recoveredValue152.length;
                  int recoveredValue154 = (arg2 - recoveredValue153);
                  int recoveredValue155 = recoveredValue144.length;
                  int recoveredValue156 = (recoveredValue154 - recoveredValue155);
                  ((com.spire.presentation.packages.spruc)(recoveredValue148)).spr_u2449_((byte[])(arg0), (int)(recoveredValue151), (int)(recoveredValue156));
                  if (recoveredValue66 == null) {
                     byte[] recoveredValue157 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                     int recoveredValue158 = recoveredValue157.length;
                     if (recoveredValue158 == 0) {
                        com.spire.presentation.packages.spruc recoveredValue159 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue160 = ((com.spire.presentation.packages.spruc)(recoveredValue159)).spr_u257E_((byte[])(recoveredValue144), (int)(0));
                        boolean recoveredValue161 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue141), (byte[])(recoveredValue144));
                        if (!((recoveredValue161 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprpjd recoveredValue165 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                           throw recoveredValue165;
                        }
                        byte[] recoveredValue166 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue63));
                        return (byte[])(recoveredValue166);
                     } else {
                        com.spire.presentation.packages.spruc recoveredValue167 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue168 = recoveredValue68.length;
                        ((com.spire.presentation.packages.spruc)(recoveredValue167)).spr_u2449_((byte[])(recoveredValue68), (int)(0), (int)(recoveredValue168));
                        com.spire.presentation.packages.spruc recoveredValue169 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue170 = ((com.spire.presentation.packages.spruc)(recoveredValue169)).spr_u257E_((byte[])(recoveredValue144), (int)(0));
                        boolean recoveredValue171 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue141), (byte[])(recoveredValue144));
                        if (!((recoveredValue171 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprpjd recoveredValue175 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                           throw recoveredValue175;
                        }
                        byte[] recoveredValue176 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue63));
                        return (byte[])(recoveredValue176);
                     }
                  } else {
                     com.spire.presentation.packages.spruc recoveredValue177 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue178 = recoveredValue66.length;
                     ((com.spire.presentation.packages.spruc)(recoveredValue177)).spr_u2449_((byte[])(recoveredValue66), (int)(0), (int)(recoveredValue178));
                     byte[] recoveredValue179 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                     int recoveredValue180 = recoveredValue179.length;
                     if (recoveredValue180 == 0) {
                        com.spire.presentation.packages.spruc recoveredValue181 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue182 = ((com.spire.presentation.packages.spruc)(recoveredValue181)).spr_u257E_((byte[])(recoveredValue144), (int)(0));
                        boolean recoveredValue183 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue141), (byte[])(recoveredValue144));
                        if (!((recoveredValue183 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprpjd recoveredValue187 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                           throw recoveredValue187;
                        }
                        byte[] recoveredValue188 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue63));
                        return (byte[])(recoveredValue188);
                     } else {
                        com.spire.presentation.packages.spruc recoveredValue189 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue190 = recoveredValue68.length;
                        ((com.spire.presentation.packages.spruc)(recoveredValue189)).spr_u2449_((byte[])(recoveredValue68), (int)(0), (int)(recoveredValue190));
                        com.spire.presentation.packages.spruc recoveredValue191 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue192 = ((com.spire.presentation.packages.spruc)(recoveredValue191)).spr_u257E_((byte[])(recoveredValue144), (int)(0));
                        boolean recoveredValue193 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue141), (byte[])(recoveredValue144));
                        if (!((recoveredValue193 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprpjd recoveredValue197 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                           throw recoveredValue197;
                        }
                        byte[] recoveredValue198 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue63));
                        return (byte[])(recoveredValue198);
                     }
                  }
               } else {
                  int recoveredValue199 = recoveredValue66.length;
                  int recoveredValue200 = (recoveredValue199 * 8);
                  com.spire.presentation.packages.sprtsa.spr_u2503__u2021_((int)(recoveredValue200), (byte[])(recoveredValue68), (int)(0));
                  int recoveredValue201 = (arg1 + arg2);
                  int recoveredValue202 = recoveredValue201;
                  com.spire.presentation.packages.spruc recoveredValue203 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                  int recoveredValue204 = ((com.spire.presentation.packages.spruc)(recoveredValue203)).spr_u2542__uFEFF__u2014_();
                  int recoveredValue205 = (recoveredValue202 - recoveredValue204);
                  byte[] recoveredValue206 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue205), (int)(recoveredValue202));
                  byte[] recoveredValue207 = recoveredValue206;
                  int recoveredValue208 = recoveredValue206.length;
                  byte[] recoveredValue209 = new byte[recoveredValue208];
                  byte[] recoveredValue210 = recoveredValue209;
                  com.spire.presentation.packages.spruc recoveredValue211 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                  com.spire.presentation.packages.sprnld recoveredValue213 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue22));
                  ((com.spire.presentation.packages.spruc)(recoveredValue211)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue213));
                  com.spire.presentation.packages.spruc recoveredValue214 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                  byte[] recoveredValue215 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                  int recoveredValue216 = recoveredValue215.length;
                  int recoveredValue217 = (arg1 + recoveredValue216);
                  byte[] recoveredValue218 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                  int recoveredValue219 = recoveredValue218.length;
                  int recoveredValue220 = (arg2 - recoveredValue219);
                  int recoveredValue221 = recoveredValue210.length;
                  int recoveredValue222 = (recoveredValue220 - recoveredValue221);
                  ((com.spire.presentation.packages.spruc)(recoveredValue214)).spr_u2449_((byte[])(arg0), (int)(recoveredValue217), (int)(recoveredValue222));
                  if (recoveredValue66 == null) {
                     byte[] recoveredValue223 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                     int recoveredValue224 = recoveredValue223.length;
                     if (recoveredValue224 == 0) {
                        com.spire.presentation.packages.spruc recoveredValue225 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue226 = ((com.spire.presentation.packages.spruc)(recoveredValue225)).spr_u257E_((byte[])(recoveredValue210), (int)(0));
                        boolean recoveredValue227 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue207), (byte[])(recoveredValue210));
                        if (!((recoveredValue227 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprpjd recoveredValue231 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                           throw recoveredValue231;
                        }
                        byte[] recoveredValue232 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue63));
                        return (byte[])(recoveredValue232);
                     } else {
                        com.spire.presentation.packages.spruc recoveredValue233 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue234 = recoveredValue68.length;
                        ((com.spire.presentation.packages.spruc)(recoveredValue233)).spr_u2449_((byte[])(recoveredValue68), (int)(0), (int)(recoveredValue234));
                        com.spire.presentation.packages.spruc recoveredValue235 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue236 = ((com.spire.presentation.packages.spruc)(recoveredValue235)).spr_u257E_((byte[])(recoveredValue210), (int)(0));
                        boolean recoveredValue237 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue207), (byte[])(recoveredValue210));
                        if (!((recoveredValue237 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprpjd recoveredValue241 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                           throw recoveredValue241;
                        }
                        byte[] recoveredValue242 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue63));
                        return (byte[])(recoveredValue242);
                     }
                  } else {
                     com.spire.presentation.packages.spruc recoveredValue243 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue244 = recoveredValue66.length;
                     ((com.spire.presentation.packages.spruc)(recoveredValue243)).spr_u2449_((byte[])(recoveredValue66), (int)(0), (int)(recoveredValue244));
                     byte[] recoveredValue245 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                     int recoveredValue246 = recoveredValue245.length;
                     if (recoveredValue246 == 0) {
                        com.spire.presentation.packages.spruc recoveredValue247 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue248 = ((com.spire.presentation.packages.spruc)(recoveredValue247)).spr_u257E_((byte[])(recoveredValue210), (int)(0));
                        boolean recoveredValue249 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue207), (byte[])(recoveredValue210));
                        if (!((recoveredValue249 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprpjd recoveredValue253 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                           throw recoveredValue253;
                        }
                        byte[] recoveredValue254 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue63));
                        return (byte[])(recoveredValue254);
                     } else {
                        com.spire.presentation.packages.spruc recoveredValue255 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue256 = recoveredValue68.length;
                        ((com.spire.presentation.packages.spruc)(recoveredValue255)).spr_u2449_((byte[])(recoveredValue68), (int)(0), (int)(recoveredValue256));
                        com.spire.presentation.packages.spruc recoveredValue257 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue258 = ((com.spire.presentation.packages.spruc)(recoveredValue257)).spr_u257E_((byte[])(recoveredValue210), (int)(0));
                        boolean recoveredValue259 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue207), (byte[])(recoveredValue210));
                        if (!((recoveredValue259 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprpjd recoveredValue263 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                           throw recoveredValue263;
                        }
                        byte[] recoveredValue264 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue47), (int)(0), (int)(recoveredValue63));
                        return (byte[])(recoveredValue264);
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprxdd recoveredValue265 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2019_;
            com.spire.presentation.packages.sprnjd recoveredValue270 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)((new com.spire.presentation.packages.sprnld((byte[])(recoveredValue17)))), (byte[])((((com.spire.presentation.packages.sprhfd)(this)).spr_u2031_)));
            ((com.spire.presentation.packages.sprxdd)(recoveredValue265)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue270));
            com.spire.presentation.packages.sprxdd recoveredValue271 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2019_;
            byte[] recoveredValue272 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
            int recoveredValue273 = recoveredValue272.length;
            int recoveredValue274 = (arg2 - recoveredValue273);
            com.spire.presentation.packages.spruc recoveredValue275 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
            int recoveredValue276 = ((com.spire.presentation.packages.spruc)(recoveredValue275)).spr_u2542__uFEFF__u2014_();
            int recoveredValue277 = (recoveredValue274 - recoveredValue276);
            int recoveredValue278 = ((com.spire.presentation.packages.sprxdd)(recoveredValue271)).spr_u2584__uFEFF__u2014_((int)(recoveredValue277));
            byte[] recoveredValue279 = new byte[recoveredValue278];
            byte[] recoveredValue280 = recoveredValue279;
            com.spire.presentation.packages.sprxdd recoveredValue281 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2019_;
            byte[] recoveredValue282 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
            int recoveredValue283 = recoveredValue282.length;
            int recoveredValue284 = (arg1 + recoveredValue283);
            byte[] recoveredValue285 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
            int recoveredValue286 = recoveredValue285.length;
            int recoveredValue287 = (arg2 - recoveredValue286);
            com.spire.presentation.packages.spruc recoveredValue288 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
            int recoveredValue289 = ((com.spire.presentation.packages.spruc)(recoveredValue288)).spr_u2542__uFEFF__u2014_();
            int recoveredValue290 = (recoveredValue287 - recoveredValue289);
            int recoveredValue291 = ((com.spire.presentation.packages.sprxdd)(recoveredValue281)).spr_u257E__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue284), (int)(recoveredValue290), (byte[])(recoveredValue280), (int)(0));
            int recoveredValue292 = recoveredValue291;
            com.spire.presentation.packages.sprxdd recoveredValue293 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2019_;
            int recoveredValue294 = ((com.spire.presentation.packages.sprxdd)(recoveredValue293)).spr_u257E_((byte[])(recoveredValue280), (int)(recoveredValue292));
            int recoveredValue295 = (recoveredValue292 + recoveredValue294);
            int recoveredValue296 = recoveredValue295;
            com.spire.presentation.packages.sprbmd recoveredValue297 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u00A9_;
            byte[] recoveredValue298 = ((com.spire.presentation.packages.sprbmd)(recoveredValue297)).spr_u2529__u2030_();
            byte[] recoveredValue299 = recoveredValue298;
            byte[] recoveredValue300 = new byte[4];
            byte[] recoveredValue301 = recoveredValue300;
            byte[] recoveredValue302 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
            int recoveredValue303 = recoveredValue302.length;
            if (recoveredValue303 == 0) {
               int recoveredValue304 = (arg1 + arg2);
               int recoveredValue305 = recoveredValue304;
               com.spire.presentation.packages.spruc recoveredValue306 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
               int recoveredValue307 = ((com.spire.presentation.packages.spruc)(recoveredValue306)).spr_u2542__uFEFF__u2014_();
               int recoveredValue308 = (recoveredValue305 - recoveredValue307);
               byte[] recoveredValue309 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue308), (int)(recoveredValue305));
               byte[] recoveredValue310 = recoveredValue309;
               int recoveredValue311 = recoveredValue309.length;
               byte[] recoveredValue312 = new byte[recoveredValue311];
               byte[] recoveredValue313 = recoveredValue312;
               com.spire.presentation.packages.spruc recoveredValue314 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
               com.spire.presentation.packages.sprnld recoveredValue316 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue22));
               ((com.spire.presentation.packages.spruc)(recoveredValue314)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue316));
               com.spire.presentation.packages.spruc recoveredValue317 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
               byte[] recoveredValue318 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
               int recoveredValue319 = recoveredValue318.length;
               int recoveredValue320 = (arg1 + recoveredValue319);
               byte[] recoveredValue321 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
               int recoveredValue322 = recoveredValue321.length;
               int recoveredValue323 = (arg2 - recoveredValue322);
               int recoveredValue324 = recoveredValue313.length;
               int recoveredValue325 = (recoveredValue323 - recoveredValue324);
               ((com.spire.presentation.packages.spruc)(recoveredValue317)).spr_u2449_((byte[])(arg0), (int)(recoveredValue320), (int)(recoveredValue325));
               if (recoveredValue299 == null) {
                  byte[] recoveredValue326 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                  int recoveredValue327 = recoveredValue326.length;
                  if (recoveredValue327 == 0) {
                     com.spire.presentation.packages.spruc recoveredValue328 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue329 = ((com.spire.presentation.packages.spruc)(recoveredValue328)).spr_u257E_((byte[])(recoveredValue313), (int)(0));
                     boolean recoveredValue330 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue310), (byte[])(recoveredValue313));
                     if (!((recoveredValue330 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprpjd recoveredValue334 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                        throw recoveredValue334;
                     }
                     byte[] recoveredValue335 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue280), (int)(0), (int)(recoveredValue296));
                     return (byte[])(recoveredValue335);
                  } else {
                     com.spire.presentation.packages.spruc recoveredValue336 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue337 = recoveredValue301.length;
                     ((com.spire.presentation.packages.spruc)(recoveredValue336)).spr_u2449_((byte[])(recoveredValue301), (int)(0), (int)(recoveredValue337));
                     com.spire.presentation.packages.spruc recoveredValue338 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue339 = ((com.spire.presentation.packages.spruc)(recoveredValue338)).spr_u257E_((byte[])(recoveredValue313), (int)(0));
                     boolean recoveredValue340 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue310), (byte[])(recoveredValue313));
                     if (!((recoveredValue340 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprpjd recoveredValue344 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                        throw recoveredValue344;
                     }
                     byte[] recoveredValue345 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue280), (int)(0), (int)(recoveredValue296));
                     return (byte[])(recoveredValue345);
                  }
               } else {
                  com.spire.presentation.packages.spruc recoveredValue346 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                  int recoveredValue347 = recoveredValue299.length;
                  ((com.spire.presentation.packages.spruc)(recoveredValue346)).spr_u2449_((byte[])(recoveredValue299), (int)(0), (int)(recoveredValue347));
                  byte[] recoveredValue348 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                  int recoveredValue349 = recoveredValue348.length;
                  if (recoveredValue349 == 0) {
                     com.spire.presentation.packages.spruc recoveredValue350 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue351 = ((com.spire.presentation.packages.spruc)(recoveredValue350)).spr_u257E_((byte[])(recoveredValue313), (int)(0));
                     boolean recoveredValue352 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue310), (byte[])(recoveredValue313));
                     if (!((recoveredValue352 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprpjd recoveredValue356 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                        throw recoveredValue356;
                     }
                     byte[] recoveredValue357 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue280), (int)(0), (int)(recoveredValue296));
                     return (byte[])(recoveredValue357);
                  } else {
                     com.spire.presentation.packages.spruc recoveredValue358 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue359 = recoveredValue301.length;
                     ((com.spire.presentation.packages.spruc)(recoveredValue358)).spr_u2449_((byte[])(recoveredValue301), (int)(0), (int)(recoveredValue359));
                     com.spire.presentation.packages.spruc recoveredValue360 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue361 = ((com.spire.presentation.packages.spruc)(recoveredValue360)).spr_u257E_((byte[])(recoveredValue313), (int)(0));
                     boolean recoveredValue362 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue310), (byte[])(recoveredValue313));
                     if (!((recoveredValue362 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprpjd recoveredValue366 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                        throw recoveredValue366;
                     }
                     byte[] recoveredValue367 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue280), (int)(0), (int)(recoveredValue296));
                     return (byte[])(recoveredValue367);
                  }
               }
            } else {
               if (recoveredValue299 == null) {
                  int recoveredValue368 = (arg1 + arg2);
                  int recoveredValue369 = recoveredValue368;
                  com.spire.presentation.packages.spruc recoveredValue370 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                  int recoveredValue371 = ((com.spire.presentation.packages.spruc)(recoveredValue370)).spr_u2542__uFEFF__u2014_();
                  int recoveredValue372 = (recoveredValue369 - recoveredValue371);
                  byte[] recoveredValue373 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue372), (int)(recoveredValue369));
                  byte[] recoveredValue374 = recoveredValue373;
                  int recoveredValue375 = recoveredValue373.length;
                  byte[] recoveredValue376 = new byte[recoveredValue375];
                  byte[] recoveredValue377 = recoveredValue376;
                  com.spire.presentation.packages.spruc recoveredValue378 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                  com.spire.presentation.packages.sprnld recoveredValue380 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue22));
                  ((com.spire.presentation.packages.spruc)(recoveredValue378)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue380));
                  com.spire.presentation.packages.spruc recoveredValue381 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                  byte[] recoveredValue382 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                  int recoveredValue383 = recoveredValue382.length;
                  int recoveredValue384 = (arg1 + recoveredValue383);
                  byte[] recoveredValue385 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                  int recoveredValue386 = recoveredValue385.length;
                  int recoveredValue387 = (arg2 - recoveredValue386);
                  int recoveredValue388 = recoveredValue377.length;
                  int recoveredValue389 = (recoveredValue387 - recoveredValue388);
                  ((com.spire.presentation.packages.spruc)(recoveredValue381)).spr_u2449_((byte[])(arg0), (int)(recoveredValue384), (int)(recoveredValue389));
                  if (recoveredValue299 == null) {
                     byte[] recoveredValue390 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                     int recoveredValue391 = recoveredValue390.length;
                     if (recoveredValue391 == 0) {
                        com.spire.presentation.packages.spruc recoveredValue392 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue393 = ((com.spire.presentation.packages.spruc)(recoveredValue392)).spr_u257E_((byte[])(recoveredValue377), (int)(0));
                        boolean recoveredValue394 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue374), (byte[])(recoveredValue377));
                        if (!((recoveredValue394 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprpjd recoveredValue398 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                           throw recoveredValue398;
                        }
                        byte[] recoveredValue399 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue280), (int)(0), (int)(recoveredValue296));
                        return (byte[])(recoveredValue399);
                     } else {
                        com.spire.presentation.packages.spruc recoveredValue400 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue401 = recoveredValue301.length;
                        ((com.spire.presentation.packages.spruc)(recoveredValue400)).spr_u2449_((byte[])(recoveredValue301), (int)(0), (int)(recoveredValue401));
                        com.spire.presentation.packages.spruc recoveredValue402 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue403 = ((com.spire.presentation.packages.spruc)(recoveredValue402)).spr_u257E_((byte[])(recoveredValue377), (int)(0));
                        boolean recoveredValue404 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue374), (byte[])(recoveredValue377));
                        if (!((recoveredValue404 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprpjd recoveredValue408 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                           throw recoveredValue408;
                        }
                        byte[] recoveredValue409 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue280), (int)(0), (int)(recoveredValue296));
                        return (byte[])(recoveredValue409);
                     }
                  } else {
                     com.spire.presentation.packages.spruc recoveredValue410 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue411 = recoveredValue299.length;
                     ((com.spire.presentation.packages.spruc)(recoveredValue410)).spr_u2449_((byte[])(recoveredValue299), (int)(0), (int)(recoveredValue411));
                     byte[] recoveredValue412 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                     int recoveredValue413 = recoveredValue412.length;
                     if (recoveredValue413 == 0) {
                        com.spire.presentation.packages.spruc recoveredValue414 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue415 = ((com.spire.presentation.packages.spruc)(recoveredValue414)).spr_u257E_((byte[])(recoveredValue377), (int)(0));
                        boolean recoveredValue416 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue374), (byte[])(recoveredValue377));
                        if (!((recoveredValue416 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprpjd recoveredValue420 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                           throw recoveredValue420;
                        }
                        byte[] recoveredValue421 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue280), (int)(0), (int)(recoveredValue296));
                        return (byte[])(recoveredValue421);
                     } else {
                        com.spire.presentation.packages.spruc recoveredValue422 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue423 = recoveredValue301.length;
                        ((com.spire.presentation.packages.spruc)(recoveredValue422)).spr_u2449_((byte[])(recoveredValue301), (int)(0), (int)(recoveredValue423));
                        com.spire.presentation.packages.spruc recoveredValue424 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue425 = ((com.spire.presentation.packages.spruc)(recoveredValue424)).spr_u257E_((byte[])(recoveredValue377), (int)(0));
                        boolean recoveredValue426 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue374), (byte[])(recoveredValue377));
                        if (!((recoveredValue426 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprpjd recoveredValue430 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                           throw recoveredValue430;
                        }
                        byte[] recoveredValue431 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue280), (int)(0), (int)(recoveredValue296));
                        return (byte[])(recoveredValue431);
                     }
                  }
               } else {
                  int recoveredValue432 = recoveredValue299.length;
                  int recoveredValue433 = (recoveredValue432 * 8);
                  com.spire.presentation.packages.sprtsa.spr_u2503__u2021_((int)(recoveredValue433), (byte[])(recoveredValue301), (int)(0));
                  int recoveredValue434 = (arg1 + arg2);
                  int recoveredValue435 = recoveredValue434;
                  com.spire.presentation.packages.spruc recoveredValue436 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                  int recoveredValue437 = ((com.spire.presentation.packages.spruc)(recoveredValue436)).spr_u2542__uFEFF__u2014_();
                  int recoveredValue438 = (recoveredValue435 - recoveredValue437);
                  byte[] recoveredValue439 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue438), (int)(recoveredValue435));
                  byte[] recoveredValue440 = recoveredValue439;
                  int recoveredValue441 = recoveredValue439.length;
                  byte[] recoveredValue442 = new byte[recoveredValue441];
                  byte[] recoveredValue443 = recoveredValue442;
                  com.spire.presentation.packages.spruc recoveredValue444 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                  com.spire.presentation.packages.sprnld recoveredValue446 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue22));
                  ((com.spire.presentation.packages.spruc)(recoveredValue444)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue446));
                  com.spire.presentation.packages.spruc recoveredValue447 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                  byte[] recoveredValue448 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                  int recoveredValue449 = recoveredValue448.length;
                  int recoveredValue450 = (arg1 + recoveredValue449);
                  byte[] recoveredValue451 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                  int recoveredValue452 = recoveredValue451.length;
                  int recoveredValue453 = (arg2 - recoveredValue452);
                  int recoveredValue454 = recoveredValue443.length;
                  int recoveredValue455 = (recoveredValue453 - recoveredValue454);
                  ((com.spire.presentation.packages.spruc)(recoveredValue447)).spr_u2449_((byte[])(arg0), (int)(recoveredValue450), (int)(recoveredValue455));
                  if (recoveredValue299 == null) {
                     byte[] recoveredValue456 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                     int recoveredValue457 = recoveredValue456.length;
                     if (recoveredValue457 == 0) {
                        com.spire.presentation.packages.spruc recoveredValue458 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue459 = ((com.spire.presentation.packages.spruc)(recoveredValue458)).spr_u257E_((byte[])(recoveredValue443), (int)(0));
                        boolean recoveredValue460 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue440), (byte[])(recoveredValue443));
                        if (!((recoveredValue460 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprpjd recoveredValue464 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                           throw recoveredValue464;
                        }
                        byte[] recoveredValue465 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue280), (int)(0), (int)(recoveredValue296));
                        return (byte[])(recoveredValue465);
                     } else {
                        com.spire.presentation.packages.spruc recoveredValue466 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue467 = recoveredValue301.length;
                        ((com.spire.presentation.packages.spruc)(recoveredValue466)).spr_u2449_((byte[])(recoveredValue301), (int)(0), (int)(recoveredValue467));
                        com.spire.presentation.packages.spruc recoveredValue468 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue469 = ((com.spire.presentation.packages.spruc)(recoveredValue468)).spr_u257E_((byte[])(recoveredValue443), (int)(0));
                        boolean recoveredValue470 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue440), (byte[])(recoveredValue443));
                        if (!((recoveredValue470 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprpjd recoveredValue474 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                           throw recoveredValue474;
                        }
                        byte[] recoveredValue475 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue280), (int)(0), (int)(recoveredValue296));
                        return (byte[])(recoveredValue475);
                     }
                  } else {
                     com.spire.presentation.packages.spruc recoveredValue476 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue477 = recoveredValue299.length;
                     ((com.spire.presentation.packages.spruc)(recoveredValue476)).spr_u2449_((byte[])(recoveredValue299), (int)(0), (int)(recoveredValue477));
                     byte[] recoveredValue478 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                     int recoveredValue479 = recoveredValue478.length;
                     if (recoveredValue479 == 0) {
                        com.spire.presentation.packages.spruc recoveredValue480 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue481 = ((com.spire.presentation.packages.spruc)(recoveredValue480)).spr_u257E_((byte[])(recoveredValue443), (int)(0));
                        boolean recoveredValue482 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue440), (byte[])(recoveredValue443));
                        if (!((recoveredValue482 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprpjd recoveredValue486 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                           throw recoveredValue486;
                        }
                        byte[] recoveredValue487 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue280), (int)(0), (int)(recoveredValue296));
                        return (byte[])(recoveredValue487);
                     } else {
                        com.spire.presentation.packages.spruc recoveredValue488 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue489 = recoveredValue301.length;
                        ((com.spire.presentation.packages.spruc)(recoveredValue488)).spr_u2449_((byte[])(recoveredValue301), (int)(0), (int)(recoveredValue489));
                        com.spire.presentation.packages.spruc recoveredValue490 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue491 = ((com.spire.presentation.packages.spruc)(recoveredValue490)).spr_u257E_((byte[])(recoveredValue443), (int)(0));
                        boolean recoveredValue492 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue440), (byte[])(recoveredValue443));
                        if (!((recoveredValue492 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprpjd recoveredValue496 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                           throw recoveredValue496;
                        }
                        byte[] recoveredValue497 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue280), (int)(0), (int)(recoveredValue296));
                        return (byte[])(recoveredValue497);
                     }
                  }
               }
            }
         }
      } else {
         byte[] recoveredValue498 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
         int recoveredValue499 = recoveredValue498.length;
         int recoveredValue500 = (arg2 - recoveredValue499);
         com.spire.presentation.packages.spruc recoveredValue501 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
         int recoveredValue502 = ((com.spire.presentation.packages.spruc)(recoveredValue501)).spr_u2542__uFEFF__u2014_();
         int recoveredValue503 = (recoveredValue500 - recoveredValue502);
         byte[] recoveredValue504 = new byte[recoveredValue503];
         byte[] recoveredValue505 = recoveredValue504;
         com.spire.presentation.packages.sprbmd recoveredValue506 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u00A9_;
         int recoveredValue507 = ((com.spire.presentation.packages.sprbmd)(recoveredValue506)).spr_u2506__u2031_();
         int recoveredValue508 = (recoveredValue507 / 8);
         byte[] recoveredValue509 = new byte[recoveredValue508];
         byte[] recoveredValue510 = recoveredValue509;
         int recoveredValue511 = recoveredValue505.length;
         int recoveredValue512 = recoveredValue510.length;
         int recoveredValue513 = (recoveredValue511 + recoveredValue512);
         byte[] recoveredValue514 = new byte[recoveredValue513];
         byte[] recoveredValue515 = recoveredValue514;
         com.spire.presentation.packages.sprib recoveredValue516 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2020_;
         int recoveredValue517 = recoveredValue515.length;
         int recoveredValue518 = ((com.spire.presentation.packages.sprib)(recoveredValue516)).spr_u2507__uFEFF__u2014_((byte[])(recoveredValue515), (int)(0), (int)(recoveredValue517));
         byte[] recoveredValue519 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
         int recoveredValue520 = recoveredValue519.length;
         if (recoveredValue520 == 0) {
            int recoveredValue521 = recoveredValue505.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue515), (int)(0), (java.lang.Object)(recoveredValue505), (int)(0), (int)(recoveredValue521));
            int recoveredValue522 = recoveredValue505.length;
            int recoveredValue523 = recoveredValue510.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue515), (int)(recoveredValue522), (java.lang.Object)(recoveredValue510), (int)(0), (int)(recoveredValue523));
            int recoveredValue524 = recoveredValue505.length;
            byte[] recoveredValue525 = new byte[recoveredValue524];
            byte[] recoveredValue526 = recoveredValue525;
            int recoveredValue527 = 0;
            int recoveredValue528 = (int)(recoveredValue527);
            int recoveredValue529 = (int)(0);
            looprecoveredValue530: while (true) {
               int recoveredValue531 = recoveredValue505.length;
               if (recoveredValue529 == recoveredValue531) {
                  int recoveredValue532 = recoveredValue505.length;
                  int recoveredValue533 = recoveredValue532;
                  com.spire.presentation.packages.sprbmd recoveredValue534 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u00A9_;
                  byte[] recoveredValue535 = ((com.spire.presentation.packages.sprbmd)(recoveredValue534)).spr_u2529__u2030_();
                  byte[] recoveredValue536 = recoveredValue535;
                  byte[] recoveredValue537 = new byte[4];
                  byte[] recoveredValue538 = recoveredValue537;
                  byte[] recoveredValue539 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                  int recoveredValue540 = recoveredValue539.length;
                  if (recoveredValue540 == 0) {
                     int recoveredValue541 = (arg1 + arg2);
                     int recoveredValue542 = recoveredValue541;
                     com.spire.presentation.packages.spruc recoveredValue543 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue544 = ((com.spire.presentation.packages.spruc)(recoveredValue543)).spr_u2542__uFEFF__u2014_();
                     int recoveredValue545 = (recoveredValue542 - recoveredValue544);
                     byte[] recoveredValue546 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue545), (int)(recoveredValue542));
                     byte[] recoveredValue547 = recoveredValue546;
                     int recoveredValue548 = recoveredValue546.length;
                     byte[] recoveredValue549 = new byte[recoveredValue548];
                     byte[] recoveredValue550 = recoveredValue549;
                     com.spire.presentation.packages.spruc recoveredValue551 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     com.spire.presentation.packages.sprnld recoveredValue553 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue510));
                     ((com.spire.presentation.packages.spruc)(recoveredValue551)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue553));
                     com.spire.presentation.packages.spruc recoveredValue554 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     byte[] recoveredValue555 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                     int recoveredValue556 = recoveredValue555.length;
                     int recoveredValue557 = (arg1 + recoveredValue556);
                     byte[] recoveredValue558 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                     int recoveredValue559 = recoveredValue558.length;
                     int recoveredValue560 = (arg2 - recoveredValue559);
                     int recoveredValue561 = recoveredValue550.length;
                     int recoveredValue562 = (recoveredValue560 - recoveredValue561);
                     ((com.spire.presentation.packages.spruc)(recoveredValue554)).spr_u2449_((byte[])(arg0), (int)(recoveredValue557), (int)(recoveredValue562));
                     if (recoveredValue536 == null) {
                        byte[] recoveredValue563 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                        int recoveredValue564 = recoveredValue563.length;
                        if (recoveredValue564 == 0) {
                           com.spire.presentation.packages.spruc recoveredValue565 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                           int recoveredValue566 = ((com.spire.presentation.packages.spruc)(recoveredValue565)).spr_u257E_((byte[])(recoveredValue550), (int)(0));
                           boolean recoveredValue567 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue547), (byte[])(recoveredValue550));
                           if (!((recoveredValue567 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprpjd recoveredValue571 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                              throw recoveredValue571;
                           }
                           byte[] recoveredValue572 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue526), (int)(0), (int)(recoveredValue533));
                           return (byte[])(recoveredValue572);
                        } else {
                           com.spire.presentation.packages.spruc recoveredValue573 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                           int recoveredValue574 = recoveredValue538.length;
                           ((com.spire.presentation.packages.spruc)(recoveredValue573)).spr_u2449_((byte[])(recoveredValue538), (int)(0), (int)(recoveredValue574));
                           com.spire.presentation.packages.spruc recoveredValue575 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                           int recoveredValue576 = ((com.spire.presentation.packages.spruc)(recoveredValue575)).spr_u257E_((byte[])(recoveredValue550), (int)(0));
                           boolean recoveredValue577 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue547), (byte[])(recoveredValue550));
                           if (!((recoveredValue577 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprpjd recoveredValue581 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                              throw recoveredValue581;
                           }
                           byte[] recoveredValue582 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue526), (int)(0), (int)(recoveredValue533));
                           return (byte[])(recoveredValue582);
                        }
                     } else {
                        com.spire.presentation.packages.spruc recoveredValue583 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue584 = recoveredValue536.length;
                        ((com.spire.presentation.packages.spruc)(recoveredValue583)).spr_u2449_((byte[])(recoveredValue536), (int)(0), (int)(recoveredValue584));
                        byte[] recoveredValue585 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                        int recoveredValue586 = recoveredValue585.length;
                        if (recoveredValue586 == 0) {
                           com.spire.presentation.packages.spruc recoveredValue587 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                           int recoveredValue588 = ((com.spire.presentation.packages.spruc)(recoveredValue587)).spr_u257E_((byte[])(recoveredValue550), (int)(0));
                           boolean recoveredValue589 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue547), (byte[])(recoveredValue550));
                           if (!((recoveredValue589 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprpjd recoveredValue593 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                              throw recoveredValue593;
                           }
                           byte[] recoveredValue594 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue526), (int)(0), (int)(recoveredValue533));
                           return (byte[])(recoveredValue594);
                        } else {
                           com.spire.presentation.packages.spruc recoveredValue595 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                           int recoveredValue596 = recoveredValue538.length;
                           ((com.spire.presentation.packages.spruc)(recoveredValue595)).spr_u2449_((byte[])(recoveredValue538), (int)(0), (int)(recoveredValue596));
                           com.spire.presentation.packages.spruc recoveredValue597 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                           int recoveredValue598 = ((com.spire.presentation.packages.spruc)(recoveredValue597)).spr_u257E_((byte[])(recoveredValue550), (int)(0));
                           boolean recoveredValue599 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue547), (byte[])(recoveredValue550));
                           if (!((recoveredValue599 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprpjd recoveredValue603 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                              throw recoveredValue603;
                           }
                           byte[] recoveredValue604 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue526), (int)(0), (int)(recoveredValue533));
                           return (byte[])(recoveredValue604);
                        }
                     }
                  } else {
                     if (recoveredValue536 == null) {
                        int recoveredValue605 = (arg1 + arg2);
                        int recoveredValue606 = recoveredValue605;
                        com.spire.presentation.packages.spruc recoveredValue607 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue608 = ((com.spire.presentation.packages.spruc)(recoveredValue607)).spr_u2542__uFEFF__u2014_();
                        int recoveredValue609 = (recoveredValue606 - recoveredValue608);
                        byte[] recoveredValue610 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue609), (int)(recoveredValue606));
                        byte[] recoveredValue611 = recoveredValue610;
                        int recoveredValue612 = recoveredValue610.length;
                        byte[] recoveredValue613 = new byte[recoveredValue612];
                        byte[] recoveredValue614 = recoveredValue613;
                        com.spire.presentation.packages.spruc recoveredValue615 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        com.spire.presentation.packages.sprnld recoveredValue617 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue510));
                        ((com.spire.presentation.packages.spruc)(recoveredValue615)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue617));
                        com.spire.presentation.packages.spruc recoveredValue618 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        byte[] recoveredValue619 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                        int recoveredValue620 = recoveredValue619.length;
                        int recoveredValue621 = (arg1 + recoveredValue620);
                        byte[] recoveredValue622 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                        int recoveredValue623 = recoveredValue622.length;
                        int recoveredValue624 = (arg2 - recoveredValue623);
                        int recoveredValue625 = recoveredValue614.length;
                        int recoveredValue626 = (recoveredValue624 - recoveredValue625);
                        ((com.spire.presentation.packages.spruc)(recoveredValue618)).spr_u2449_((byte[])(arg0), (int)(recoveredValue621), (int)(recoveredValue626));
                        if (recoveredValue536 == null) {
                           byte[] recoveredValue627 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                           int recoveredValue628 = recoveredValue627.length;
                           if (recoveredValue628 == 0) {
                              com.spire.presentation.packages.spruc recoveredValue629 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue630 = ((com.spire.presentation.packages.spruc)(recoveredValue629)).spr_u257E_((byte[])(recoveredValue614), (int)(0));
                              boolean recoveredValue631 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue611), (byte[])(recoveredValue614));
                              if (!((recoveredValue631 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprpjd recoveredValue635 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                                 throw recoveredValue635;
                              }
                              byte[] recoveredValue636 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue526), (int)(0), (int)(recoveredValue533));
                              return (byte[])(recoveredValue636);
                           } else {
                              com.spire.presentation.packages.spruc recoveredValue637 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue638 = recoveredValue538.length;
                              ((com.spire.presentation.packages.spruc)(recoveredValue637)).spr_u2449_((byte[])(recoveredValue538), (int)(0), (int)(recoveredValue638));
                              com.spire.presentation.packages.spruc recoveredValue639 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue640 = ((com.spire.presentation.packages.spruc)(recoveredValue639)).spr_u257E_((byte[])(recoveredValue614), (int)(0));
                              boolean recoveredValue641 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue611), (byte[])(recoveredValue614));
                              if (!((recoveredValue641 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprpjd recoveredValue645 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                                 throw recoveredValue645;
                              }
                              byte[] recoveredValue646 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue526), (int)(0), (int)(recoveredValue533));
                              return (byte[])(recoveredValue646);
                           }
                        } else {
                           com.spire.presentation.packages.spruc recoveredValue647 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                           int recoveredValue648 = recoveredValue536.length;
                           ((com.spire.presentation.packages.spruc)(recoveredValue647)).spr_u2449_((byte[])(recoveredValue536), (int)(0), (int)(recoveredValue648));
                           byte[] recoveredValue649 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                           int recoveredValue650 = recoveredValue649.length;
                           if (recoveredValue650 == 0) {
                              com.spire.presentation.packages.spruc recoveredValue651 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue652 = ((com.spire.presentation.packages.spruc)(recoveredValue651)).spr_u257E_((byte[])(recoveredValue614), (int)(0));
                              boolean recoveredValue653 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue611), (byte[])(recoveredValue614));
                              if (!((recoveredValue653 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprpjd recoveredValue657 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                                 throw recoveredValue657;
                              }
                              byte[] recoveredValue658 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue526), (int)(0), (int)(recoveredValue533));
                              return (byte[])(recoveredValue658);
                           } else {
                              com.spire.presentation.packages.spruc recoveredValue659 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue660 = recoveredValue538.length;
                              ((com.spire.presentation.packages.spruc)(recoveredValue659)).spr_u2449_((byte[])(recoveredValue538), (int)(0), (int)(recoveredValue660));
                              com.spire.presentation.packages.spruc recoveredValue661 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue662 = ((com.spire.presentation.packages.spruc)(recoveredValue661)).spr_u257E_((byte[])(recoveredValue614), (int)(0));
                              boolean recoveredValue663 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue611), (byte[])(recoveredValue614));
                              if (!((recoveredValue663 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprpjd recoveredValue667 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                                 throw recoveredValue667;
                              }
                              byte[] recoveredValue668 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue526), (int)(0), (int)(recoveredValue533));
                              return (byte[])(recoveredValue668);
                           }
                        }
                     } else {
                        int recoveredValue669 = recoveredValue536.length;
                        int recoveredValue670 = (recoveredValue669 * 8);
                        com.spire.presentation.packages.sprtsa.spr_u2503__u2021_((int)(recoveredValue670), (byte[])(recoveredValue538), (int)(0));
                        int recoveredValue671 = (arg1 + arg2);
                        int recoveredValue672 = recoveredValue671;
                        com.spire.presentation.packages.spruc recoveredValue673 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue674 = ((com.spire.presentation.packages.spruc)(recoveredValue673)).spr_u2542__uFEFF__u2014_();
                        int recoveredValue675 = (recoveredValue672 - recoveredValue674);
                        byte[] recoveredValue676 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue675), (int)(recoveredValue672));
                        byte[] recoveredValue677 = recoveredValue676;
                        int recoveredValue678 = recoveredValue676.length;
                        byte[] recoveredValue679 = new byte[recoveredValue678];
                        byte[] recoveredValue680 = recoveredValue679;
                        com.spire.presentation.packages.spruc recoveredValue681 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        com.spire.presentation.packages.sprnld recoveredValue683 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue510));
                        ((com.spire.presentation.packages.spruc)(recoveredValue681)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue683));
                        com.spire.presentation.packages.spruc recoveredValue684 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        byte[] recoveredValue685 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                        int recoveredValue686 = recoveredValue685.length;
                        int recoveredValue687 = (arg1 + recoveredValue686);
                        byte[] recoveredValue688 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                        int recoveredValue689 = recoveredValue688.length;
                        int recoveredValue690 = (arg2 - recoveredValue689);
                        int recoveredValue691 = recoveredValue680.length;
                        int recoveredValue692 = (recoveredValue690 - recoveredValue691);
                        ((com.spire.presentation.packages.spruc)(recoveredValue684)).spr_u2449_((byte[])(arg0), (int)(recoveredValue687), (int)(recoveredValue692));
                        if (recoveredValue536 == null) {
                           byte[] recoveredValue693 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                           int recoveredValue694 = recoveredValue693.length;
                           if (recoveredValue694 == 0) {
                              com.spire.presentation.packages.spruc recoveredValue695 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue696 = ((com.spire.presentation.packages.spruc)(recoveredValue695)).spr_u257E_((byte[])(recoveredValue680), (int)(0));
                              boolean recoveredValue697 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue677), (byte[])(recoveredValue680));
                              if (!((recoveredValue697 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprpjd recoveredValue701 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                                 throw recoveredValue701;
                              }
                              byte[] recoveredValue702 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue526), (int)(0), (int)(recoveredValue533));
                              return (byte[])(recoveredValue702);
                           } else {
                              com.spire.presentation.packages.spruc recoveredValue703 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue704 = recoveredValue538.length;
                              ((com.spire.presentation.packages.spruc)(recoveredValue703)).spr_u2449_((byte[])(recoveredValue538), (int)(0), (int)(recoveredValue704));
                              com.spire.presentation.packages.spruc recoveredValue705 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue706 = ((com.spire.presentation.packages.spruc)(recoveredValue705)).spr_u257E_((byte[])(recoveredValue680), (int)(0));
                              boolean recoveredValue707 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue677), (byte[])(recoveredValue680));
                              if (!((recoveredValue707 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprpjd recoveredValue711 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                                 throw recoveredValue711;
                              }
                              byte[] recoveredValue712 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue526), (int)(0), (int)(recoveredValue533));
                              return (byte[])(recoveredValue712);
                           }
                        } else {
                           com.spire.presentation.packages.spruc recoveredValue713 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                           int recoveredValue714 = recoveredValue536.length;
                           ((com.spire.presentation.packages.spruc)(recoveredValue713)).spr_u2449_((byte[])(recoveredValue536), (int)(0), (int)(recoveredValue714));
                           byte[] recoveredValue715 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                           int recoveredValue716 = recoveredValue715.length;
                           if (recoveredValue716 == 0) {
                              com.spire.presentation.packages.spruc recoveredValue717 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue718 = ((com.spire.presentation.packages.spruc)(recoveredValue717)).spr_u257E_((byte[])(recoveredValue680), (int)(0));
                              boolean recoveredValue719 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue677), (byte[])(recoveredValue680));
                              if (!((recoveredValue719 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprpjd recoveredValue723 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                                 throw recoveredValue723;
                              }
                              byte[] recoveredValue724 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue526), (int)(0), (int)(recoveredValue533));
                              return (byte[])(recoveredValue724);
                           } else {
                              com.spire.presentation.packages.spruc recoveredValue725 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue726 = recoveredValue538.length;
                              ((com.spire.presentation.packages.spruc)(recoveredValue725)).spr_u2449_((byte[])(recoveredValue538), (int)(0), (int)(recoveredValue726));
                              com.spire.presentation.packages.spruc recoveredValue727 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue728 = ((com.spire.presentation.packages.spruc)(recoveredValue727)).spr_u257E_((byte[])(recoveredValue680), (int)(0));
                              boolean recoveredValue729 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue677), (byte[])(recoveredValue680));
                              if (!((recoveredValue729 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprpjd recoveredValue733 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                                 throw recoveredValue733;
                              }
                              byte[] recoveredValue734 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue526), (int)(0), (int)(recoveredValue533));
                              return (byte[])(recoveredValue734);
                           }
                        }
                     }
                  }
               } else {
                  byte[] recoveredValue735 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                  int recoveredValue736 = recoveredValue735.length;
                  int recoveredValue737 = (arg1 + recoveredValue736);
                  int recoveredValue738 = (recoveredValue737 + recoveredValue528);
                  byte recoveredValue739 = arg0[recoveredValue738];
                  byte recoveredValue740 = recoveredValue505[recoveredValue528];
                  int recoveredValue741 = (recoveredValue739 ^ recoveredValue740);
                  byte recoveredValue742 = (byte)(recoveredValue741);
                  int recoveredValue743 = recoveredValue528 + (1);
                  recoveredValue526[recoveredValue528] = recoveredValue742;
                  int recoveredValue744 = (int)(recoveredValue743);
                  int recoveredValue745 = (int)(recoveredValue743);
                  recoveredValue528 = recoveredValue744;
                  recoveredValue529 = recoveredValue745;
                  continue looprecoveredValue530;
               }
            }
         } else {
            int recoveredValue746 = recoveredValue510.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue515), (int)(0), (java.lang.Object)(recoveredValue510), (int)(0), (int)(recoveredValue746));
            int recoveredValue747 = recoveredValue510.length;
            int recoveredValue748 = recoveredValue505.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue515), (int)(recoveredValue747), (java.lang.Object)(recoveredValue505), (int)(0), (int)(recoveredValue748));
            int recoveredValue749 = recoveredValue505.length;
            byte[] recoveredValue750 = new byte[recoveredValue749];
            byte[] recoveredValue751 = recoveredValue750;
            int recoveredValue752 = 0;
            int recoveredValue753 = (int)(recoveredValue752);
            int recoveredValue754 = (int)(0);
            looprecoveredValue755: while (true) {
               int recoveredValue756 = recoveredValue505.length;
               if (recoveredValue754 == recoveredValue756) {
                  int recoveredValue757 = recoveredValue505.length;
                  int recoveredValue758 = recoveredValue757;
                  com.spire.presentation.packages.sprbmd recoveredValue759 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u00A9_;
                  byte[] recoveredValue760 = ((com.spire.presentation.packages.sprbmd)(recoveredValue759)).spr_u2529__u2030_();
                  byte[] recoveredValue761 = recoveredValue760;
                  byte[] recoveredValue762 = new byte[4];
                  byte[] recoveredValue763 = recoveredValue762;
                  byte[] recoveredValue764 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                  int recoveredValue765 = recoveredValue764.length;
                  if (recoveredValue765 == 0) {
                     int recoveredValue766 = (arg1 + arg2);
                     int recoveredValue767 = recoveredValue766;
                     com.spire.presentation.packages.spruc recoveredValue768 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     int recoveredValue769 = ((com.spire.presentation.packages.spruc)(recoveredValue768)).spr_u2542__uFEFF__u2014_();
                     int recoveredValue770 = (recoveredValue767 - recoveredValue769);
                     byte[] recoveredValue771 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue770), (int)(recoveredValue767));
                     byte[] recoveredValue772 = recoveredValue771;
                     int recoveredValue773 = recoveredValue771.length;
                     byte[] recoveredValue774 = new byte[recoveredValue773];
                     byte[] recoveredValue775 = recoveredValue774;
                     com.spire.presentation.packages.spruc recoveredValue776 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     com.spire.presentation.packages.sprnld recoveredValue778 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue510));
                     ((com.spire.presentation.packages.spruc)(recoveredValue776)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue778));
                     com.spire.presentation.packages.spruc recoveredValue779 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                     byte[] recoveredValue780 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                     int recoveredValue781 = recoveredValue780.length;
                     int recoveredValue782 = (arg1 + recoveredValue781);
                     byte[] recoveredValue783 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                     int recoveredValue784 = recoveredValue783.length;
                     int recoveredValue785 = (arg2 - recoveredValue784);
                     int recoveredValue786 = recoveredValue775.length;
                     int recoveredValue787 = (recoveredValue785 - recoveredValue786);
                     ((com.spire.presentation.packages.spruc)(recoveredValue779)).spr_u2449_((byte[])(arg0), (int)(recoveredValue782), (int)(recoveredValue787));
                     if (recoveredValue761 == null) {
                        byte[] recoveredValue788 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                        int recoveredValue789 = recoveredValue788.length;
                        if (recoveredValue789 == 0) {
                           com.spire.presentation.packages.spruc recoveredValue790 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                           int recoveredValue791 = ((com.spire.presentation.packages.spruc)(recoveredValue790)).spr_u257E_((byte[])(recoveredValue775), (int)(0));
                           boolean recoveredValue792 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue772), (byte[])(recoveredValue775));
                           if (!((recoveredValue792 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprpjd recoveredValue796 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                              throw recoveredValue796;
                           }
                           byte[] recoveredValue797 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue751), (int)(0), (int)(recoveredValue758));
                           return (byte[])(recoveredValue797);
                        } else {
                           com.spire.presentation.packages.spruc recoveredValue798 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                           int recoveredValue799 = recoveredValue763.length;
                           ((com.spire.presentation.packages.spruc)(recoveredValue798)).spr_u2449_((byte[])(recoveredValue763), (int)(0), (int)(recoveredValue799));
                           com.spire.presentation.packages.spruc recoveredValue800 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                           int recoveredValue801 = ((com.spire.presentation.packages.spruc)(recoveredValue800)).spr_u257E_((byte[])(recoveredValue775), (int)(0));
                           boolean recoveredValue802 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue772), (byte[])(recoveredValue775));
                           if (!((recoveredValue802 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprpjd recoveredValue806 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                              throw recoveredValue806;
                           }
                           byte[] recoveredValue807 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue751), (int)(0), (int)(recoveredValue758));
                           return (byte[])(recoveredValue807);
                        }
                     } else {
                        com.spire.presentation.packages.spruc recoveredValue808 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue809 = recoveredValue761.length;
                        ((com.spire.presentation.packages.spruc)(recoveredValue808)).spr_u2449_((byte[])(recoveredValue761), (int)(0), (int)(recoveredValue809));
                        byte[] recoveredValue810 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                        int recoveredValue811 = recoveredValue810.length;
                        if (recoveredValue811 == 0) {
                           com.spire.presentation.packages.spruc recoveredValue812 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                           int recoveredValue813 = ((com.spire.presentation.packages.spruc)(recoveredValue812)).spr_u257E_((byte[])(recoveredValue775), (int)(0));
                           boolean recoveredValue814 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue772), (byte[])(recoveredValue775));
                           if (!((recoveredValue814 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprpjd recoveredValue818 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                              throw recoveredValue818;
                           }
                           byte[] recoveredValue819 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue751), (int)(0), (int)(recoveredValue758));
                           return (byte[])(recoveredValue819);
                        } else {
                           com.spire.presentation.packages.spruc recoveredValue820 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                           int recoveredValue821 = recoveredValue763.length;
                           ((com.spire.presentation.packages.spruc)(recoveredValue820)).spr_u2449_((byte[])(recoveredValue763), (int)(0), (int)(recoveredValue821));
                           com.spire.presentation.packages.spruc recoveredValue822 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                           int recoveredValue823 = ((com.spire.presentation.packages.spruc)(recoveredValue822)).spr_u257E_((byte[])(recoveredValue775), (int)(0));
                           boolean recoveredValue824 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue772), (byte[])(recoveredValue775));
                           if (!((recoveredValue824 ? 1 : 0) != 0)) {
                              com.spire.presentation.packages.sprpjd recoveredValue828 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                              throw recoveredValue828;
                           }
                           byte[] recoveredValue829 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue751), (int)(0), (int)(recoveredValue758));
                           return (byte[])(recoveredValue829);
                        }
                     }
                  } else {
                     if (recoveredValue761 == null) {
                        int recoveredValue830 = (arg1 + arg2);
                        int recoveredValue831 = recoveredValue830;
                        com.spire.presentation.packages.spruc recoveredValue832 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue833 = ((com.spire.presentation.packages.spruc)(recoveredValue832)).spr_u2542__uFEFF__u2014_();
                        int recoveredValue834 = (recoveredValue831 - recoveredValue833);
                        byte[] recoveredValue835 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue834), (int)(recoveredValue831));
                        byte[] recoveredValue836 = recoveredValue835;
                        int recoveredValue837 = recoveredValue835.length;
                        byte[] recoveredValue838 = new byte[recoveredValue837];
                        byte[] recoveredValue839 = recoveredValue838;
                        com.spire.presentation.packages.spruc recoveredValue840 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        com.spire.presentation.packages.sprnld recoveredValue842 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue510));
                        ((com.spire.presentation.packages.spruc)(recoveredValue840)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue842));
                        com.spire.presentation.packages.spruc recoveredValue843 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        byte[] recoveredValue844 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                        int recoveredValue845 = recoveredValue844.length;
                        int recoveredValue846 = (arg1 + recoveredValue845);
                        byte[] recoveredValue847 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                        int recoveredValue848 = recoveredValue847.length;
                        int recoveredValue849 = (arg2 - recoveredValue848);
                        int recoveredValue850 = recoveredValue839.length;
                        int recoveredValue851 = (recoveredValue849 - recoveredValue850);
                        ((com.spire.presentation.packages.spruc)(recoveredValue843)).spr_u2449_((byte[])(arg0), (int)(recoveredValue846), (int)(recoveredValue851));
                        if (recoveredValue761 == null) {
                           byte[] recoveredValue852 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                           int recoveredValue853 = recoveredValue852.length;
                           if (recoveredValue853 == 0) {
                              com.spire.presentation.packages.spruc recoveredValue854 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue855 = ((com.spire.presentation.packages.spruc)(recoveredValue854)).spr_u257E_((byte[])(recoveredValue839), (int)(0));
                              boolean recoveredValue856 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue836), (byte[])(recoveredValue839));
                              if (!((recoveredValue856 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprpjd recoveredValue860 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                                 throw recoveredValue860;
                              }
                              byte[] recoveredValue861 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue751), (int)(0), (int)(recoveredValue758));
                              return (byte[])(recoveredValue861);
                           } else {
                              com.spire.presentation.packages.spruc recoveredValue862 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue863 = recoveredValue763.length;
                              ((com.spire.presentation.packages.spruc)(recoveredValue862)).spr_u2449_((byte[])(recoveredValue763), (int)(0), (int)(recoveredValue863));
                              com.spire.presentation.packages.spruc recoveredValue864 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue865 = ((com.spire.presentation.packages.spruc)(recoveredValue864)).spr_u257E_((byte[])(recoveredValue839), (int)(0));
                              boolean recoveredValue866 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue836), (byte[])(recoveredValue839));
                              if (!((recoveredValue866 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprpjd recoveredValue870 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                                 throw recoveredValue870;
                              }
                              byte[] recoveredValue871 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue751), (int)(0), (int)(recoveredValue758));
                              return (byte[])(recoveredValue871);
                           }
                        } else {
                           com.spire.presentation.packages.spruc recoveredValue872 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                           int recoveredValue873 = recoveredValue761.length;
                           ((com.spire.presentation.packages.spruc)(recoveredValue872)).spr_u2449_((byte[])(recoveredValue761), (int)(0), (int)(recoveredValue873));
                           byte[] recoveredValue874 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                           int recoveredValue875 = recoveredValue874.length;
                           if (recoveredValue875 == 0) {
                              com.spire.presentation.packages.spruc recoveredValue876 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue877 = ((com.spire.presentation.packages.spruc)(recoveredValue876)).spr_u257E_((byte[])(recoveredValue839), (int)(0));
                              boolean recoveredValue878 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue836), (byte[])(recoveredValue839));
                              if (!((recoveredValue878 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprpjd recoveredValue882 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                                 throw recoveredValue882;
                              }
                              byte[] recoveredValue883 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue751), (int)(0), (int)(recoveredValue758));
                              return (byte[])(recoveredValue883);
                           } else {
                              com.spire.presentation.packages.spruc recoveredValue884 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue885 = recoveredValue763.length;
                              ((com.spire.presentation.packages.spruc)(recoveredValue884)).spr_u2449_((byte[])(recoveredValue763), (int)(0), (int)(recoveredValue885));
                              com.spire.presentation.packages.spruc recoveredValue886 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue887 = ((com.spire.presentation.packages.spruc)(recoveredValue886)).spr_u257E_((byte[])(recoveredValue839), (int)(0));
                              boolean recoveredValue888 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue836), (byte[])(recoveredValue839));
                              if (!((recoveredValue888 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprpjd recoveredValue892 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                                 throw recoveredValue892;
                              }
                              byte[] recoveredValue893 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue751), (int)(0), (int)(recoveredValue758));
                              return (byte[])(recoveredValue893);
                           }
                        }
                     } else {
                        int recoveredValue894 = recoveredValue761.length;
                        int recoveredValue895 = (recoveredValue894 * 8);
                        com.spire.presentation.packages.sprtsa.spr_u2503__u2021_((int)(recoveredValue895), (byte[])(recoveredValue763), (int)(0));
                        int recoveredValue896 = (arg1 + arg2);
                        int recoveredValue897 = recoveredValue896;
                        com.spire.presentation.packages.spruc recoveredValue898 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        int recoveredValue899 = ((com.spire.presentation.packages.spruc)(recoveredValue898)).spr_u2542__uFEFF__u2014_();
                        int recoveredValue900 = (recoveredValue897 - recoveredValue899);
                        byte[] recoveredValue901 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(arg0), (int)(recoveredValue900), (int)(recoveredValue897));
                        byte[] recoveredValue902 = recoveredValue901;
                        int recoveredValue903 = recoveredValue901.length;
                        byte[] recoveredValue904 = new byte[recoveredValue903];
                        byte[] recoveredValue905 = recoveredValue904;
                        com.spire.presentation.packages.spruc recoveredValue906 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        com.spire.presentation.packages.sprnld recoveredValue908 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue510));
                        ((com.spire.presentation.packages.spruc)(recoveredValue906)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue908));
                        com.spire.presentation.packages.spruc recoveredValue909 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                        byte[] recoveredValue910 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                        int recoveredValue911 = recoveredValue910.length;
                        int recoveredValue912 = (arg1 + recoveredValue911);
                        byte[] recoveredValue913 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                        int recoveredValue914 = recoveredValue913.length;
                        int recoveredValue915 = (arg2 - recoveredValue914);
                        int recoveredValue916 = recoveredValue905.length;
                        int recoveredValue917 = (recoveredValue915 - recoveredValue916);
                        ((com.spire.presentation.packages.spruc)(recoveredValue909)).spr_u2449_((byte[])(arg0), (int)(recoveredValue912), (int)(recoveredValue917));
                        if (recoveredValue761 == null) {
                           byte[] recoveredValue918 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                           int recoveredValue919 = recoveredValue918.length;
                           if (recoveredValue919 == 0) {
                              com.spire.presentation.packages.spruc recoveredValue920 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue921 = ((com.spire.presentation.packages.spruc)(recoveredValue920)).spr_u257E_((byte[])(recoveredValue905), (int)(0));
                              boolean recoveredValue922 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue902), (byte[])(recoveredValue905));
                              if (!((recoveredValue922 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprpjd recoveredValue926 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                                 throw recoveredValue926;
                              }
                              byte[] recoveredValue927 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue751), (int)(0), (int)(recoveredValue758));
                              return (byte[])(recoveredValue927);
                           } else {
                              com.spire.presentation.packages.spruc recoveredValue928 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue929 = recoveredValue763.length;
                              ((com.spire.presentation.packages.spruc)(recoveredValue928)).spr_u2449_((byte[])(recoveredValue763), (int)(0), (int)(recoveredValue929));
                              com.spire.presentation.packages.spruc recoveredValue930 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue931 = ((com.spire.presentation.packages.spruc)(recoveredValue930)).spr_u257E_((byte[])(recoveredValue905), (int)(0));
                              boolean recoveredValue932 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue902), (byte[])(recoveredValue905));
                              if (!((recoveredValue932 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprpjd recoveredValue936 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                                 throw recoveredValue936;
                              }
                              byte[] recoveredValue937 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue751), (int)(0), (int)(recoveredValue758));
                              return (byte[])(recoveredValue937);
                           }
                        } else {
                           com.spire.presentation.packages.spruc recoveredValue938 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                           int recoveredValue939 = recoveredValue761.length;
                           ((com.spire.presentation.packages.spruc)(recoveredValue938)).spr_u2449_((byte[])(recoveredValue761), (int)(0), (int)(recoveredValue939));
                           byte[] recoveredValue940 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                           int recoveredValue941 = recoveredValue940.length;
                           if (recoveredValue941 == 0) {
                              com.spire.presentation.packages.spruc recoveredValue942 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue943 = ((com.spire.presentation.packages.spruc)(recoveredValue942)).spr_u257E_((byte[])(recoveredValue905), (int)(0));
                              boolean recoveredValue944 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue902), (byte[])(recoveredValue905));
                              if (!((recoveredValue944 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprpjd recoveredValue948 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                                 throw recoveredValue948;
                              }
                              byte[] recoveredValue949 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue751), (int)(0), (int)(recoveredValue758));
                              return (byte[])(recoveredValue949);
                           } else {
                              com.spire.presentation.packages.spruc recoveredValue950 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue951 = recoveredValue763.length;
                              ((com.spire.presentation.packages.spruc)(recoveredValue950)).spr_u2449_((byte[])(recoveredValue763), (int)(0), (int)(recoveredValue951));
                              com.spire.presentation.packages.spruc recoveredValue952 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                              int recoveredValue953 = ((com.spire.presentation.packages.spruc)(recoveredValue952)).spr_u257E_((byte[])(recoveredValue905), (int)(0));
                              boolean recoveredValue954 = com.spire.presentation.packages.sprzra.spr_u233C__u2021_((byte[])(recoveredValue902), (byte[])(recoveredValue905));
                              if (!((recoveredValue954 ? 1 : 0) != 0)) {
                                 com.spire.presentation.packages.sprpjd recoveredValue958 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprxvr.spr_u2156__u201C_((java.lang.String)(("t\u0003K\fQ\u0004YMp,~C"))))));
                                 throw recoveredValue958;
                              }
                              byte[] recoveredValue959 = com.spire.presentation.packages.sprzra.spr_u25A7__u201D_((byte[])(recoveredValue751), (int)(0), (int)(recoveredValue758));
                              return (byte[])(recoveredValue959);
                           }
                        }
                     }
                  }
               } else {
                  byte[] recoveredValue960 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
                  int recoveredValue961 = recoveredValue960.length;
                  int recoveredValue962 = (arg1 + recoveredValue961);
                  int recoveredValue963 = (recoveredValue962 + recoveredValue753);
                  byte recoveredValue964 = arg0[recoveredValue963];
                  byte recoveredValue965 = recoveredValue505[recoveredValue753];
                  int recoveredValue966 = (recoveredValue964 ^ recoveredValue965);
                  byte recoveredValue967 = (byte)(recoveredValue966);
                  int recoveredValue968 = recoveredValue753 + (1);
                  recoveredValue751[recoveredValue753] = recoveredValue967;
                  int recoveredValue969 = (int)(recoveredValue968);
                  int recoveredValue970 = (int)(recoveredValue968);
                  recoveredValue753 = recoveredValue969;
                  recoveredValue754 = recoveredValue970;
                  continue looprecoveredValue755;
               }
            }
         }
      }
   }

   private byte[] spr_u203C__u06E9_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprpjd {
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = null;
      java.lang.Object recoveredValue2 = null;
      java.lang.Object recoveredValue3 = null;
      com.spire.presentation.packages.sprxdd recoveredValue4 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2019_;
      if (recoveredValue4 != null) {
         com.spire.presentation.packages.sprbmd recoveredValue5 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u00A9_;
         com.spire.presentation.packages.sprxcd recoveredValue6 = (com.spire.presentation.packages.sprxcd)((java.lang.Object)(recoveredValue5));
         int recoveredValue7 = ((com.spire.presentation.packages.sprxcd)(recoveredValue6)).spr_u2539__u2030_();
         int recoveredValue8 = (recoveredValue7 / 8);
         byte[] recoveredValue9 = new byte[recoveredValue8];
         byte[] recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprbmd recoveredValue11 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u00A9_;
         int recoveredValue12 = ((com.spire.presentation.packages.sprbmd)(recoveredValue11)).spr_u2506__u2031_();
         int recoveredValue13 = (recoveredValue12 / 8);
         byte[] recoveredValue14 = new byte[recoveredValue13];
         byte[] recoveredValue15 = recoveredValue14;
         int recoveredValue16 = recoveredValue10.length;
         int recoveredValue17 = recoveredValue15.length;
         int recoveredValue18 = (recoveredValue16 + recoveredValue17);
         byte[] recoveredValue19 = new byte[recoveredValue18];
         byte[] recoveredValue20 = recoveredValue19;
         com.spire.presentation.packages.sprib recoveredValue21 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2020_;
         int recoveredValue22 = recoveredValue20.length;
         int recoveredValue23 = ((com.spire.presentation.packages.sprib)(recoveredValue21)).spr_u2507__uFEFF__u2014_((byte[])(recoveredValue20), (int)(0), (int)(recoveredValue22));
         int recoveredValue24 = recoveredValue10.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue20), (int)(0), (java.lang.Object)(recoveredValue10), (int)(0), (int)(recoveredValue24));
         int recoveredValue25 = recoveredValue10.length;
         int recoveredValue26 = recoveredValue15.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue20), (int)(recoveredValue25), (java.lang.Object)(recoveredValue15), (int)(0), (int)(recoveredValue26));
         byte[] recoveredValue27 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2031_;
         joinrecoveredValue28: {
   if (recoveredValue27 == null) {
            com.spire.presentation.packages.sprxdd recoveredValue29 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2019_;
            com.spire.presentation.packages.sprnld recoveredValue31 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue10));
            ((com.spire.presentation.packages.sprxdd)(recoveredValue29)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue31));
            
            break joinrecoveredValue28;
         } else {
            com.spire.presentation.packages.sprxdd recoveredValue33 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2019_;
            com.spire.presentation.packages.sprnjd recoveredValue38 = new com.spire.presentation.packages.sprnjd((com.spire.presentation.packages.sprt)((new com.spire.presentation.packages.sprnld((byte[])(recoveredValue10)))), (byte[])((((com.spire.presentation.packages.sprhfd)(this)).spr_u2031_)));
            ((com.spire.presentation.packages.sprxdd)(recoveredValue33)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue38));
            
            break joinrecoveredValue28;
         }
         }
         com.spire.presentation.packages.sprxdd recoveredValue40 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2019_;
         int recoveredValue41 = ((com.spire.presentation.packages.sprxdd)(recoveredValue40)).spr_u2584__uFEFF__u2014_((int)(arg2));
         byte[] recoveredValue42 = new byte[recoveredValue41];
         byte[] recoveredValue43 = recoveredValue42;
         com.spire.presentation.packages.sprxdd recoveredValue44 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2019_;
         int recoveredValue45 = ((com.spire.presentation.packages.sprxdd)(recoveredValue44)).spr_u257E__uFEFF__u2014_((byte[])(arg0), (int)(arg1), (int)(arg2), (byte[])(recoveredValue43), (int)(0));
         int recoveredValue46 = recoveredValue45;
         com.spire.presentation.packages.sprxdd recoveredValue47 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2019_;
         int recoveredValue48 = ((com.spire.presentation.packages.sprxdd)(recoveredValue47)).spr_u257E_((byte[])(recoveredValue43), (int)(recoveredValue46));
         int recoveredValue49 = (recoveredValue45 + recoveredValue48);
         int recoveredValue50 = recoveredValue49;
         com.spire.presentation.packages.sprbmd recoveredValue51 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u00A9_;
         byte[] recoveredValue52 = ((com.spire.presentation.packages.sprbmd)(recoveredValue51)).spr_u2529__u2030_();
         byte[] recoveredValue53 = recoveredValue52;
         byte[] recoveredValue54 = new byte[4];
         byte[] recoveredValue55 = recoveredValue54;
         byte[] recoveredValue56 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
         int recoveredValue57 = recoveredValue56.length;
         joinrecoveredValue58: {
   if (recoveredValue57 == 0) {
            
            break joinrecoveredValue58;
         } else {
            if (recoveredValue53 == null) {
               
               break joinrecoveredValue58;
            } else {
               int recoveredValue61 = recoveredValue53.length;
               int recoveredValue62 = (recoveredValue61 * 8);
               com.spire.presentation.packages.sprtsa.spr_u2503__u2021_((int)(recoveredValue62), (byte[])(recoveredValue55), (int)(0));
               
               break joinrecoveredValue58;
            }
         }
         }
         com.spire.presentation.packages.spruc recoveredValue64 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
         int recoveredValue65 = ((com.spire.presentation.packages.spruc)(recoveredValue64)).spr_u2542__uFEFF__u2014_();
         byte[] recoveredValue66 = new byte[recoveredValue65];
         byte[] recoveredValue67 = recoveredValue66;
         com.spire.presentation.packages.spruc recoveredValue68 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
         com.spire.presentation.packages.sprnld recoveredValue70 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue15));
         ((com.spire.presentation.packages.spruc)(recoveredValue68)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue70));
         com.spire.presentation.packages.spruc recoveredValue71 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
         int recoveredValue72 = recoveredValue43.length;
         ((com.spire.presentation.packages.spruc)(recoveredValue71)).spr_u2449_((byte[])(recoveredValue43), (int)(0), (int)(recoveredValue72));
         joinrecoveredValue73: {
   if (recoveredValue53 == null) {
            
            break joinrecoveredValue73;
         } else {
            com.spire.presentation.packages.spruc recoveredValue75 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
            int recoveredValue76 = recoveredValue53.length;
            ((com.spire.presentation.packages.spruc)(recoveredValue75)).spr_u2449_((byte[])(recoveredValue53), (int)(0), (int)(recoveredValue76));
            
            break joinrecoveredValue73;
         }
         }
         byte[] recoveredValue78 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
         int recoveredValue79 = recoveredValue78.length;
         joinrecoveredValue80: {
   if (recoveredValue79 == 0) {
            
            break joinrecoveredValue80;
         } else {
            com.spire.presentation.packages.spruc recoveredValue82 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
            int recoveredValue83 = recoveredValue55.length;
            ((com.spire.presentation.packages.spruc)(recoveredValue82)).spr_u2449_((byte[])(recoveredValue55), (int)(0), (int)(recoveredValue83));
            
            break joinrecoveredValue80;
         }
         }
         com.spire.presentation.packages.spruc recoveredValue85 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
         int recoveredValue86 = ((com.spire.presentation.packages.spruc)(recoveredValue85)).spr_u257E_((byte[])(recoveredValue67), (int)(0));
         byte[] recoveredValue87 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
         int recoveredValue88 = recoveredValue87.length;
         int recoveredValue89 = (recoveredValue88 + recoveredValue50);
         int recoveredValue90 = recoveredValue67.length;
         int recoveredValue91 = (recoveredValue89 + recoveredValue90);
         byte[] recoveredValue92 = new byte[recoveredValue91];
         byte[] recoveredValue93 = recoveredValue92;
         byte[] recoveredValue94 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
         byte[] recoveredValue95 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
         int recoveredValue96 = recoveredValue95.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue94), (int)(0), (java.lang.Object)(recoveredValue93), (int)(0), (int)(recoveredValue96));
         byte[] recoveredValue97 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
         int recoveredValue98 = recoveredValue97.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue43), (int)(0), (java.lang.Object)(recoveredValue93), (int)(recoveredValue98), (int)(recoveredValue50));
         byte[] recoveredValue99 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
         int recoveredValue100 = recoveredValue99.length;
         int recoveredValue101 = (recoveredValue100 + recoveredValue50);
         int recoveredValue102 = recoveredValue67.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue67), (int)(0), (java.lang.Object)(recoveredValue93), (int)(recoveredValue101), (int)(recoveredValue102));
         return (byte[])(recoveredValue93);
      } else {
         byte[] recoveredValue103 = new byte[arg2];
         byte[] recoveredValue104 = recoveredValue103;
         com.spire.presentation.packages.sprbmd recoveredValue105 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u00A9_;
         int recoveredValue106 = ((com.spire.presentation.packages.sprbmd)(recoveredValue105)).spr_u2506__u2031_();
         int recoveredValue107 = (recoveredValue106 / 8);
         byte[] recoveredValue108 = new byte[recoveredValue107];
         byte[] recoveredValue109 = recoveredValue108;
         int recoveredValue110 = recoveredValue104.length;
         int recoveredValue111 = recoveredValue109.length;
         int recoveredValue112 = (recoveredValue110 + recoveredValue111);
         byte[] recoveredValue113 = new byte[recoveredValue112];
         byte[] recoveredValue114 = recoveredValue113;
         com.spire.presentation.packages.sprib recoveredValue115 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2020_;
         int recoveredValue116 = recoveredValue114.length;
         int recoveredValue117 = ((com.spire.presentation.packages.sprib)(recoveredValue115)).spr_u2507__uFEFF__u2014_((byte[])(recoveredValue114), (int)(0), (int)(recoveredValue116));
         byte[] recoveredValue118 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
         int recoveredValue119 = recoveredValue118.length;
         joinrecoveredValue120: {
   if (recoveredValue119 == 0) {
            int recoveredValue121 = recoveredValue104.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue114), (int)(0), (java.lang.Object)(recoveredValue104), (int)(0), (int)(recoveredValue121));
            int recoveredValue122 = recoveredValue109.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue114), (int)(arg2), (java.lang.Object)(recoveredValue109), (int)(0), (int)(recoveredValue122));
            
            break joinrecoveredValue120;
         } else {
            int recoveredValue124 = recoveredValue109.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue114), (int)(0), (java.lang.Object)(recoveredValue109), (int)(0), (int)(recoveredValue124));
            int recoveredValue125 = recoveredValue109.length;
            int recoveredValue126 = recoveredValue104.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue114), (int)(recoveredValue125), (java.lang.Object)(recoveredValue104), (int)(0), (int)(recoveredValue126));
            
            break joinrecoveredValue120;
         }
         }
         byte[] recoveredValue128 = new byte[arg2];
         byte[] recoveredValue129 = recoveredValue128;
         int recoveredValue130 = 0;
         int recoveredValue131 = (int)(recoveredValue130);
         int recoveredValue132 = (int)(0);
         looprecoveredValue133: while (true) {
            if (recoveredValue132 == arg2) {
               int recoveredValue134 = arg2;
               com.spire.presentation.packages.sprbmd recoveredValue135 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u00A9_;
               byte[] recoveredValue136 = ((com.spire.presentation.packages.sprbmd)(recoveredValue135)).spr_u2529__u2030_();
               byte[] recoveredValue137 = recoveredValue136;
               byte[] recoveredValue138 = new byte[4];
               byte[] recoveredValue139 = recoveredValue138;
               byte[] recoveredValue140 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
               int recoveredValue141 = recoveredValue140.length;
               joinrecoveredValue142: {
         if (recoveredValue141 == 0) {
                  
                  break joinrecoveredValue142;
               } else {
                  if (recoveredValue137 == null) {
                     
                     break joinrecoveredValue142;
                  } else {
                     int recoveredValue145 = recoveredValue137.length;
                     int recoveredValue146 = (recoveredValue145 * 8);
                     com.spire.presentation.packages.sprtsa.spr_u2503__u2021_((int)(recoveredValue146), (byte[])(recoveredValue139), (int)(0));
                     
                     break joinrecoveredValue142;
                  }
               }
               }
               com.spire.presentation.packages.spruc recoveredValue148 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
               int recoveredValue149 = ((com.spire.presentation.packages.spruc)(recoveredValue148)).spr_u2542__uFEFF__u2014_();
               byte[] recoveredValue150 = new byte[recoveredValue149];
               byte[] recoveredValue151 = recoveredValue150;
               com.spire.presentation.packages.spruc recoveredValue152 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
               com.spire.presentation.packages.sprnld recoveredValue154 = new com.spire.presentation.packages.sprnld((byte[])(recoveredValue109));
               ((com.spire.presentation.packages.spruc)(recoveredValue152)).spr_u25A2__uFEFF__u2014_((com.spire.presentation.packages.sprt)(recoveredValue154));
               com.spire.presentation.packages.spruc recoveredValue155 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
               int recoveredValue156 = recoveredValue129.length;
               ((com.spire.presentation.packages.spruc)(recoveredValue155)).spr_u2449_((byte[])(recoveredValue129), (int)(0), (int)(recoveredValue156));
               joinrecoveredValue157: {
         if (recoveredValue137 == null) {
                  
                  break joinrecoveredValue157;
               } else {
                  com.spire.presentation.packages.spruc recoveredValue159 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                  int recoveredValue160 = recoveredValue137.length;
                  ((com.spire.presentation.packages.spruc)(recoveredValue159)).spr_u2449_((byte[])(recoveredValue137), (int)(0), (int)(recoveredValue160));
                  
                  break joinrecoveredValue157;
               }
               }
               byte[] recoveredValue162 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
               int recoveredValue163 = recoveredValue162.length;
               joinrecoveredValue164: {
         if (recoveredValue163 == 0) {
                  
                  break joinrecoveredValue164;
               } else {
                  com.spire.presentation.packages.spruc recoveredValue166 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
                  int recoveredValue167 = recoveredValue139.length;
                  ((com.spire.presentation.packages.spruc)(recoveredValue166)).spr_u2449_((byte[])(recoveredValue139), (int)(0), (int)(recoveredValue167));
                  
                  break joinrecoveredValue164;
               }
               }
               com.spire.presentation.packages.spruc recoveredValue169 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2022_;
               int recoveredValue170 = ((com.spire.presentation.packages.spruc)(recoveredValue169)).spr_u257E_((byte[])(recoveredValue151), (int)(0));
               byte[] recoveredValue171 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
               int recoveredValue172 = recoveredValue171.length;
               int recoveredValue173 = (recoveredValue172 + recoveredValue134);
               int recoveredValue174 = recoveredValue151.length;
               int recoveredValue175 = (recoveredValue173 + recoveredValue174);
               byte[] recoveredValue176 = new byte[recoveredValue175];
               byte[] recoveredValue177 = recoveredValue176;
               byte[] recoveredValue178 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
               byte[] recoveredValue179 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
               int recoveredValue180 = recoveredValue179.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue178), (int)(0), (java.lang.Object)(recoveredValue177), (int)(0), (int)(recoveredValue180));
               byte[] recoveredValue181 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
               int recoveredValue182 = recoveredValue181.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue129), (int)(0), (java.lang.Object)(recoveredValue177), (int)(recoveredValue182), (int)(recoveredValue134));
               byte[] recoveredValue183 = ((com.spire.presentation.packages.sprhfd)(this)).spr_u2021_;
               int recoveredValue184 = recoveredValue183.length;
               int recoveredValue185 = (recoveredValue184 + recoveredValue134);
               int recoveredValue186 = recoveredValue151.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue151), (int)(0), (java.lang.Object)(recoveredValue177), (int)(recoveredValue185), (int)(recoveredValue186));
               return (byte[])(recoveredValue177);
            } else {
               int recoveredValue187 = (arg1 + recoveredValue131);
               byte recoveredValue188 = arg0[recoveredValue187];
               byte recoveredValue189 = recoveredValue104[recoveredValue131];
               int recoveredValue190 = (recoveredValue188 ^ recoveredValue189);
               byte recoveredValue191 = (byte)(recoveredValue190);
               int recoveredValue192 = recoveredValue131 + (1);
               recoveredValue129[recoveredValue131] = recoveredValue191;
               int recoveredValue193 = (int)(recoveredValue192);
               int recoveredValue194 = (int)(recoveredValue192);
               recoveredValue131 = recoveredValue193;
               recoveredValue132 = recoveredValue194;
               continue looprecoveredValue133;
            }
         }
      }
   }
}
