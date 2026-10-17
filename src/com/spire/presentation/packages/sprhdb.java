package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;

public class sprhdb implements sprt, PrivateKey {
   private static final long spr_u2022_ = 1L;
   private int spr_u00AE_;
   private sprjta spr_u00A9_;
   private sprxta[] spr_u2019_;
   private int spr_u00B6_;
   private sprjta spr_u201C_;
   private String spr_u2018_;
   private sprkqa spr_u2020_;
   private sprxta spr_u2026_;
   private sprdcb spr_u203C_;
   private sprkqa spr_u201D_;
   private sprmpa spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprhdb)) {
         return false;
      }

      sprhdb sprhdb = (sprhdb)object;
      return this.spr_u00AE_ == sprhdb.spr_u00AE_
         && this.spr_u00B6_ == sprhdb.spr_u00B6_
         && this.spr_u2031_.equals(sprhdb.spr_u2031_)
         && this.spr_u2026_.equals(sprhdb.spr_u2026_)
         && this.spr_u00A9_.equals(sprhdb.spr_u00A9_)
         && this.spr_u2020_.equals(sprhdb.spr_u2020_)
         && this.spr_u201D_.equals(sprhdb.spr_u201D_)
         && this.spr_u201C_.equals(sprhdb.spr_u201C_);
   }

   public sprxta spr_u2242__u2042_/* $VF was: spr≂⁂ */() {
      return this.spr_u2026_;
   }

   public sprvva spr_u2158__u2020_/* $VF was: spr⅘† */() {
      return null;
   }

   public sprtzd spr_u203C__u201C_/* $VF was: spr‼“ */() {
      return new sprtzd("1.3.6.1.4.1.8301.3.1.3.4.1");
   }

   public int spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return this.spr_u00B6_;
   }

      public sprhdb(com.spire.presentation.packages.spruhb arg0) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.spruhb)(arg0)).spr_u00AE__u2042_();
      int recoveredValue1 = ((com.spire.presentation.packages.spruhb)(arg0)).spr_u2444__u00AC_();
      int recoveredValue2 = ((com.spire.presentation.packages.spruhb)(arg0)).spr_u2522__u2046_();
      com.spire.presentation.packages.sprmpa recoveredValue3 = ((com.spire.presentation.packages.spruhb)(arg0)).spr_u2580__u2020_();
      com.spire.presentation.packages.sprxta recoveredValue4 = ((com.spire.presentation.packages.spruhb)(arg0)).spr_u2242__u2042_();
      com.spire.presentation.packages.sprjta recoveredValue5 = ((com.spire.presentation.packages.spruhb)(arg0)).spr_u322F__u20E0__u2046_();
      com.spire.presentation.packages.sprkqa recoveredValue6 = ((com.spire.presentation.packages.spruhb)(arg0)).spr_u2534__u2046_();
      com.spire.presentation.packages.sprkqa recoveredValue7 = ((com.spire.presentation.packages.spruhb)(arg0)).spr_u2326__u2046_();
      com.spire.presentation.packages.sprjta recoveredValue8 = ((com.spire.presentation.packages.spruhb)(arg0)).spr_u2507__u2046_();
      com.spire.presentation.packages.sprxta[] recoveredValue9 = ((com.spire.presentation.packages.spruhb)(arg0)).spr_u2542__u2046_();
      this((java.lang.String)(recoveredValue0), (int)(recoveredValue1), (int)(recoveredValue2), (com.spire.presentation.packages.sprmpa)(recoveredValue3), (com.spire.presentation.packages.sprxta)(recoveredValue4), (com.spire.presentation.packages.sprjta)(recoveredValue5), (com.spire.presentation.packages.sprkqa)(recoveredValue6), (com.spire.presentation.packages.sprkqa)(recoveredValue7), (com.spire.presentation.packages.sprjta)(recoveredValue8), (com.spire.presentation.packages.sprxta[])(recoveredValue9));
      com.spire.presentation.packages.sprdcb recoveredValue10 = ((com.spire.presentation.packages.spruhb)(arg0)).spr_u25D1_();
      this.spr_u203C_ = recoveredValue10;
      return;
   }


   public sprkqa spr_u2326__u2046_/* $VF was: spr⌦⁆ */() {
      return this.spr_u201D_;
   }

   public String spr_u00AE__u2042_/* $VF was: spr®⁂ */() {
      return this.spr_u2018_;
   }

   public sprjta spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return this.spr_u201C_;
   }

   @Override
   public String getFormat() {
      return null;
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u00AE_;
   }

   public sprjta spr_u322F__u20E0__u2046_/* $VF was: spr㈯⃠⁆ */() {
      return this.spr_u00A9_;
   }

   public sprdcb spr_u25A9__u2046_/* $VF was: spr▩⁆ */() {
      return this.spr_u203C_;
   }

   public sprkqa spr_u2534__u2046_/* $VF was: spr┴⁆ */() {
      return this.spr_u2020_;
   }

   @Override
   public int hashCode() {
      return this.spr_u00B6_
         + this.spr_u00AE_
         + this.spr_u2031_.hashCode()
         + this.spr_u2026_.hashCode()
         + this.spr_u00A9_.hashCode()
         + this.spr_u2020_.hashCode()
         + this.spr_u201D_.hashCode()
         + this.spr_u201C_.hashCode();
   }

   @Override
   public byte[] getEncoded() {
      sprxgb sprxgb = new sprxgb(new sprtzd(this.spr_u2018_), this.spr_u00AE_, this.spr_u00B6_, this.spr_u2031_, this.spr_u2026_, this.spr_u00A9_, this.spr_u2020_, this.spr_u201D_, this.spr_u201C_, this.spr_u2019_);

      sprmke sprmkex;
      try {
         sprije sprije = new sprije(this.spr_u203C__u201C_/* $VF was: spr‼“ */(), sprume.spr_u201D_);
         sprmkex = new sprmke(sprije, sprxgb);
      } catch (IOException ioexception1) {
         ioexception1.printStackTrace();
         return null;
      }

      sprmke sprmkex__local127_14 = sprmkex;

      try {
         return sprmkex__local127_14.spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
         return null;
      }
   }

   @Override
   public String toString() {
      String s = new StringBuilder()
         .insert(0, spruqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qf\u0014d\u0016~\u0019*\u001elQ~\u0019oQi\u001en\u0014*Q*Q*Q*Q*Q0Q"))
         .append(this.spr_u00AE_)
         .append("\n")
         .toString();
      s = new StringBuilder()
         .insert(0, s)
         .append(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("9?p6|5j2v594\u007f{m3|{z4}>9{9{9{9a9"))
         .append(this.spr_u00B6_)
         .append("\n")
         .toString();
      s = new StringBuilder()
         .insert(0, s)
         .append(spruqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qc\u0003x\u0014n\u0004i\u0018h\u001doQM\u001ez\u0001kQz\u001ef\bd\u001eg\u0018k\u001d0Q"))
         .append(this.spr_u2026_)
         .append("\n")
         .toString();
      s = new StringBuilder()
         .insert(0, s)
         .append(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("9sr{a{rr46x/k2a{J\u00054j9{9{9{9{9a9"))
         .append(this.spr_u00A9_)
         .append("\n")
         .toString();
      s = new StringBuilder()
         .insert(0, s)
         .append(spruqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qz\u0014x\u001c\u007f\u0005k\u0005c\u001edQZ@*Q*Q*Q*Q*Q*Q*Q0Q"))
         .append(this.spr_u2020_)
         .append("\n")
         .toString();
      return new StringBuilder().insert(0, s).append(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("9+|)t.m:m2v59\u000b+{9{9{9{9{9{9{9a9")).append(this.spr_u201D_).toString();
   }

   public sprmpa spr_u2580__u2020_/* $VF was: spr▀† */() {
      return this.spr_u2031_;
   }

      public sprhdb(com.spire.presentation.packages.spruna arg0) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.spruna)(arg0)).spr_u00AE__u2042_();
      int recoveredValue1 = ((com.spire.presentation.packages.spruna)(arg0)).spr_u2444__u00AC_();
      int recoveredValue2 = ((com.spire.presentation.packages.spruna)(arg0)).spr_u2522__u2046_();
      com.spire.presentation.packages.sprmpa recoveredValue3 = ((com.spire.presentation.packages.spruna)(arg0)).spr_u2580__u2020_();
      com.spire.presentation.packages.sprxta recoveredValue4 = ((com.spire.presentation.packages.spruna)(arg0)).spr_u2242__u2042_();
      com.spire.presentation.packages.sprjta recoveredValue5 = ((com.spire.presentation.packages.spruna)(arg0)).spr_u322F__u20E0__u2046_();
      com.spire.presentation.packages.sprkqa recoveredValue6 = ((com.spire.presentation.packages.spruna)(arg0)).spr_u2534__u2046_();
      com.spire.presentation.packages.sprkqa recoveredValue7 = ((com.spire.presentation.packages.spruna)(arg0)).spr_u2326__u2046_();
      com.spire.presentation.packages.sprjta recoveredValue8 = ((com.spire.presentation.packages.spruna)(arg0)).spr_u2507__u2046_();
      com.spire.presentation.packages.sprxta[] recoveredValue9 = ((com.spire.presentation.packages.spruna)(arg0)).spr_u2542__u2046_();
      this((java.lang.String)(recoveredValue0), (int)(recoveredValue1), (int)(recoveredValue2), (com.spire.presentation.packages.sprmpa)(recoveredValue3), (com.spire.presentation.packages.sprxta)(recoveredValue4), (com.spire.presentation.packages.sprjta)(recoveredValue5), (com.spire.presentation.packages.sprkqa)(recoveredValue6), (com.spire.presentation.packages.sprkqa)(recoveredValue7), (com.spire.presentation.packages.sprjta)(recoveredValue8), (com.spire.presentation.packages.sprxta[])(recoveredValue9));
      return;
   }


   @Override
   public String getAlgorithm() {
      return spruqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0012O\u001dc\u0014i\u0014");
   }

      public sprhdb(java.lang.String arg0, int arg1, int arg2, com.spire.presentation.packages.sprmpa arg3, com.spire.presentation.packages.sprxta arg4, com.spire.presentation.packages.sprjta arg5, com.spire.presentation.packages.sprkqa arg6, com.spire.presentation.packages.sprkqa arg7, com.spire.presentation.packages.sprjta arg8, com.spire.presentation.packages.sprxta[] arg9) {
      super();
      this.spr_u2018_ = arg0;
      this.spr_u00AE_ = arg1;
      this.spr_u00B6_ = arg2;
      this.spr_u2031_ = arg3;
      this.spr_u2026_ = arg4;
      this.spr_u00A9_ = arg5;
      this.spr_u2020_ = arg6;
      this.spr_u201D_ = arg7;
      this.spr_u201C_ = arg8;
      this.spr_u2019_ = arg9;
      return;
   }


   public sprxta[] spr_u2542__u2046_/* $VF was: spr╂⁆ */() {
      return this.spr_u2019_;
   }
}
