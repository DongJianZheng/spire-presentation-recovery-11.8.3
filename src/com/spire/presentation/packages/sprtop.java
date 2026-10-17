package com.spire.presentation.packages;


import com.spire.presentation.packages.spraqp;
import com.spire.presentation.packages.spratp;
import com.spire.presentation.packages.sprciq;
import com.spire.presentation.packages.sprdpp;
import com.spire.presentation.packages.sprdtr;
import com.spire.presentation.packages.sprecq;
import com.spire.presentation.packages.spresp;
import com.spire.presentation.packages.spreup;
import com.spire.presentation.packages.sprevp;
import com.spire.presentation.packages.sprhla;
import com.spire.presentation.packages.sprhpp;
import com.spire.presentation.packages.sprhtp;
import com.spire.presentation.packages.sprkaq;
import com.spire.presentation.packages.sprlik;
import com.spire.presentation.packages.sprlyp;
import com.spire.presentation.packages.sprmfq;
import com.spire.presentation.packages.sprnpp;
import com.spire.presentation.packages.sprrca;
import com.spire.presentation.packages.sprria;
import com.spire.presentation.packages.sprrnp;
import com.spire.presentation.packages.sprrsp;
import com.spire.presentation.packages.sprsia;
import com.spire.presentation.packages.sprtmp;
import com.spire.presentation.packages.sprutp;
import com.spire.presentation.packages.spruvp;
import com.spire.presentation.packages.sprvqp;
import com.spire.presentation.packages.sprvwp;
import com.spire.presentation.packages.sprwda;
import com.spire.presentation.packages.sprycq;
import com.spire.presentation.packages.spryrp;
import java.net.Proxy;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

public final class sprtop implements sprria {
   private static final int spr_u2021_ = 1;
   private final sprsia spr_u2022_;
   private int spr_u00AE_ = 0;
   private static final int spr_u00A9_ = 6;
   private sprvqp spr_u2019_;
   private static final int spr_u00B6_ = 4;
   private final sprhla spr_u201C_;
   private static final int spr_u2018_ = 2;
   private final spraqp spr_u2020_;
   private static final int spr_u2026_ = 5;
   private static final int spr_u203C_ = 3;
   private static final int spr_u201D_ = 0;

   public boolean spr_u21C6__u2509_/* $VF was: spr⇆┉ */() {
      return this.spr_u00AE_ == 6;
   }

   @Override
   public void spr_u2543__u00AE_/* $VF was: spr╃® */() {
      sprutp sprutp;
      if ((sprutp = this.spr_u2020_.spr_u2447__u00AE_/* $VF was: spr⑇® */()) != null) {
         sprutp.spr_u2543__u00AE_/* $VF was: spr╃® */();
      }
   }

   @Override
   public void spr_u2532__u00AE_/* $VF was: spr┲® */() throws IOException {
      this.spr_u201C_.flush();
   }

   public sprmfq spr_u322B__u20E1__u2536_/* $VF was: spr㈫⃡┶ */() throws IOException {
      if (this.spr_u00AE_ != 1 && this.spr_u00AE_ != 3) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dB\u000fB\u000b\fN")).append(this.spr_u00AE_).toString()
         );
      }

      try {
         sprrnp sprrnp;
         sprmfq sprmfq;
         do {
            sprrnp = com.spire.presentation.packages.sprrnp.spr_u251E__u2512_/* $VF was: spr┞┒ */(this.spr_u2022_.spr_u252B__u00A9_/* $VF was: spr┫© */());
            sprmfq = new sprmfq()
               .spr_u2525__u2534_/* $VF was: spr┥┴ */(sprrnp.spr_u2031_)
               .spr_u2512__u2535_/* $VF was: spr┒┵ */(sprrnp.spr_u2018_)
               .spr_u2534__u2535_/* $VF was: spr┴┵ */(sprrnp.spr_u2020_)
               .spr_u222F__u2535_/* $VF was: spr∯┵ */(this.spr_u00AC__u2536_/* $VF was: spr¬┶ */());
         } while (sprrnp.spr_u2018_ == 100);

         this.spr_u00AE_ = 4;
         return sprmfq;
      } catch (EOFException eofexception) {
         IOException ioexception = new IOException(
            new StringBuilder()
               .insert(0, sprlik.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u0014>\u0002+\u001f8\u000e>\u001e{\u001f5\u001e{\u0015=Z(\u000e)\u001f:\u0017{\u00155Z"))
               .append(this.spr_u2020_)
               .toString()
         );
         ioexception.initCause(eofexception);
         throw ioexception;
      }
   }

   public void spr_u2122__u252B_/* $VF was: spr™┫ */(sprycq sprycq, String s) throws IOException {
      if (this.spr_u00AE_ != 0) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dB\u000fB\u000b\fN")).append(this.spr_u00AE_).toString()
         );
      }

      this.spr_u201C_.spr_u250D__u00AE_/* $VF was: spr┍® */(s).spr_u250D__u00AE_/* $VF was: spr┍® */("\r\n");
      int i = 0;
      int j = sprycq.spr_u2339_/* $VF was: spr⌹ */();

      for (int k = i; k < j; k = i) {
         sprhla sprhla = this.spr_u201C_.spr_u250D__u00AE_/* $VF was: spr┍® */(sprycq.spr_u2525__u2533_/* $VF was: spr┥┳ */(i)).spr_u250D__u00AE_/* $VF was: spr┍® */(": ");
         String s1 = sprycq.spr_u21C6__u2533_/* $VF was: spr⇆┳ */(i);
         i++;
         sprhla.spr_u250D__u00AE_/* $VF was: spr┍® */(s1).spr_u250D__u00AE_/* $VF was: spr┍® */("\r\n");
      }

      this.spr_u201C_.spr_u250D__u00AE_/* $VF was: spr┍® */("\r\n");
      this.spr_u00AE_ = 1;
   }

   public sprrca spr_u3028__u2536_/* $VF was: spr〨┶ */(sprvqp sprvqp) throws IOException {
      if (this.spr_u00AE_ != 4) {
         throw new IllegalStateException(new StringBuilder().insert(0, sprlik.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t/\u001b/\u001faZ")).append(this.spr_u00AE_).toString());
      }

      this.spr_u00AE_ = 5;
      return new spryrp(this, sprvqp);
   }

   @Override
   public sprwda spr_u2122__u00AE_/* $VF was: spr™® */(sprecq sprecq, long i) throws IOException {
      if (sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r^\u001bX\u0005S\n")
         .equalsIgnoreCase(sprecq.spr_u2540__u2533_/* $VF was: spr╀┳ */(sprlik.spr_u2156__u201C_/* $VF was: spr⅖“ */(".)\u001b5\t=\u001f)W\u001e\u00148\u0015?\u00135\u001d")))) {
         return this.spr_u2247__u2536_/* $VF was: spr≇┶ */();
      } else if (i != -1L) {
         return this.spr_u2031__u2536_/* $VF was: spr‱┶ */(i);
      } else {
         throw new IllegalStateException(
            sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "u\u000fX\u0000Y\u001a\u0016\u001dB\u001cS\u000f[NWND\u000bG\u001bS\u001dBNT\u0001R\u0017\u0016\u0019_\u001a^\u0001C\u001a\u0016\r^\u001bX\u0005S\n\u0016\u000bX\rY\n_\u0000QNY\u001c\u0016\u000f\u0016\u0005X\u0001A\u0000\u0016\rY\u0000B\u000bX\u001a\u0016\u0002S\u0000Q\u001a^O"
            )
         );
      }
   }

   @Override
   public void spr_u2535__u00AE_/* $VF was: spr┵® */(sprvqp sprvqp) {
      this.spr_u2019_ = sprvqp;
   }

   public com.spire.presentation.packages.sprrca spr_u2109__u252B_() throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprtop)(this)).spr_u00AE_;
      if (!(recoveredValue0 == 4)) {
         java.lang.IllegalStateException recoveredValue10 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlik.spr_u2156__u201C_((java.lang.String)(("\t/\u001b/\u001faZ"))))))))).append((int)((((com.spire.presentation.packages.sprtop)(this)).spr_u00AE_)))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.spraqp recoveredValue11 = ((com.spire.presentation.packages.sprtop)(this)).spr_u2020_;
      if (!(recoveredValue11 != null)) {
         java.lang.IllegalStateException recoveredValue15 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprdtr.spr_u2156__u201C_((java.lang.String)(("E\u001aD\u000bW\u0003w\u0002Z\u0001U\u000fB\u0007Y\u0000\u0016S\u000bNX\u001bZ\u0002"))))));
         throw recoveredValue15;
      }
      ((com.spire.presentation.packages.sprtop)(this)).spr_u00AE_ = 5;
      com.spire.presentation.packages.spraqp recoveredValue16 = ((com.spire.presentation.packages.sprtop)(this)).spr_u2020_;
      ((com.spire.presentation.packages.spraqp)(recoveredValue16)).spr_u2158__u2536_();
      com.spire.presentation.packages.sprhpp recoveredValue18 = new com.spire.presentation.packages.sprhpp((com.spire.presentation.packages.sprtop)(this), (com.spire.presentation.packages.sprtqp)(null));
      return (com.spire.presentation.packages.sprrca)(recoveredValue18);
   }

   public sprycq spr_u00AC__u2536_/* $VF was: spr¬┶ */() throws IOException {
      sprciq sprciq = new sprciq();

      String s;
      for (sprtop sprtop = this; (s = sprtop.spr_u2022_.spr_u252B__u00A9_/* $VF was: spr┫© */()).length() != 0; sprtop = this) {
         sprlyp.spr_u201D_.spr_u215C__u2534_/* $VF was: spr⅜┴ */(sprciq, s);
      }

      return sprciq.spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   @Override
   public spreup spr_u2019__u2122_/* $VF was: spr’™ */(sprkaq sprkaq) throws IOException {
      sprrca sprrca = this.spr_u257C__u2536_/* $VF was: spr╼┶ */(sprkaq);
      return new sprdpp(sprkaq.spr_u2546__u2533_/* $VF was: spr╆┳ */(), sprvwp.spr_u2021__u2535_/* $VF was: spr‡┵ */(sprrca));
   }

   public com.spire.presentation.packages.sprrca spr_u258B__u2536_(long arg0) throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprtop)(this)).spr_u00AE_;
      if (!(recoveredValue0 == 4)) {
         java.lang.IllegalStateException recoveredValue10 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlik.spr_u2156__u201C_((java.lang.String)(("\t/\u001b/\u001faZ"))))))))).append((int)((((com.spire.presentation.packages.sprtop)(this)).spr_u00AE_)))))).toString())));
         throw recoveredValue10;
      }
      ((com.spire.presentation.packages.sprtop)(this)).spr_u00AE_ = 5;
      com.spire.presentation.packages.sprtmp recoveredValue12 = new com.spire.presentation.packages.sprtmp((com.spire.presentation.packages.sprtop)(this), (long)(arg0));
      return (com.spire.presentation.packages.sprrca)(recoveredValue12);
   }

   @Override
   public sprmfq spr_u2519__u00AE_/* $VF was: spr┙® */() throws IOException {
      return this.spr_u322B__u20E1__u2536_/* $VF was: spr㈫⃡┶ */();
   }

   @Override
   public void spr_u233E__u00AE_/* $VF was: spr⌾® */(sprhtp sprhtp) throws IOException {
      if (this.spr_u00AE_ != 1) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dB\u000fB\u000b\fN")).append(this.spr_u00AE_).toString()
         );
      }

      this.spr_u00AE_ = 3;
      sprhtp.spr_u2516__u2536_/* $VF was: spr┖┶ */(this.spr_u201C_);
   }

   @Override
   public void spr_u322B__u20E1__u00AE_/* $VF was: spr㈫⃡® */(sprecq sprecq) throws IOException {
      this.spr_u2019_.spr_u2588__u2536_/* $VF was: spr█┶ */();
      String s = spresp.spr_u2557__u2536_/* $VF was: spr╗┶ */(sprecq, this.spr_u2019_.spr_u2159__u2536_/* $VF was: spr⅙┶ */().spr_u2595__u00AE_/* $VF was: spr▕® */().spr_u2533__u2535_/* $VF was: spr┳┵ */().type());
      this.spr_u2122__u252B_/* $VF was: spr™┫ */(sprecq.spr_u2546__u2533_/* $VF was: spr╆┳ */(), s);
   }

   public com.spire.presentation.packages.sprwda spr_u2031__u2536_(long arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprtop)(this)).spr_u00AE_;
      if (!(recoveredValue0 == 1)) {
         java.lang.IllegalStateException recoveredValue10 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlik.spr_u2156__u201C_((java.lang.String)(("\t/\u001b/\u001faZ"))))))))).append((int)((((com.spire.presentation.packages.sprtop)(this)).spr_u00AE_)))))).toString())));
         throw recoveredValue10;
      }
      ((com.spire.presentation.packages.sprtop)(this)).spr_u00AE_ = 2;
      com.spire.presentation.packages.sprrsp recoveredValue12 = new com.spire.presentation.packages.sprrsp((com.spire.presentation.packages.sprtop)(this), (long)(arg0), (com.spire.presentation.packages.sprtqp)(null));
      return (com.spire.presentation.packages.sprwda)(recoveredValue12);
   }

   public sprtop(spraqp spraqp, sprsia sprsia, sprhla sprhla) {
      this.spr_u2020_ = spraqp;
      this.spr_u2022_ = sprsia;
      this.spr_u201C_ = sprhla;
   }

   public com.spire.presentation.packages.sprwda spr_u2247__u2536_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprtop)(this)).spr_u00AE_;
      if (!(recoveredValue0 == 1)) {
         java.lang.IllegalStateException recoveredValue10 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdtr.spr_u2156__u201C_((java.lang.String)(("\u001dB\u000fB\u000b\fN"))))))))).append((int)((((com.spire.presentation.packages.sprtop)(this)).spr_u00AE_)))))).toString())));
         throw recoveredValue10;
      }
      ((com.spire.presentation.packages.sprtop)(this)).spr_u00AE_ = 2;
      com.spire.presentation.packages.spruvp recoveredValue12 = new com.spire.presentation.packages.spruvp((com.spire.presentation.packages.sprtop)(this), (com.spire.presentation.packages.sprtqp)(null));
      return (com.spire.presentation.packages.sprwda)(recoveredValue12);
   }

   private void spr_u233E__u2536_/* $VF was: spr⌾┶ */(sprnpp properties) {
      spratp deadline = properties.spr_u2580__u252B_/* $VF was: spr▀┫ */();
      properties.spr_u00A9__u2536_/* $VF was: spr©┶ */(spratp.spr_u201D_);
      deadline.spr_u250B__u2536_/* $VF was: spr┋┶ */();
      deadline.spr_u2550__u2536_/* $VF was: spr═┶ */();
   }

   public static spraqp spr_u2514__u2536_/* $VF was: spr└┶ */(sprtop connection) {
      return connection.spr_u2020_;
   }

   public static void spr_u322C__u20DD__u252B_/* $VF was: spr㈬⃝┫ */(sprtop connection, sprnpp properties) {
      connection.spr_u233E__u2536_/* $VF was: spr⌾┶ */(properties);
   }

   public static int spr_u2502__u2536_/* $VF was: spr│┶ */(sprtop connection) {
      return connection.spr_u00AE_;
   }

   public static int spr_u2591__u252B_/* $VF was: spr░┫ */(sprtop connection, int state) {
      return connection.spr_u00AE_ = state;
   }

   public static /* synthetic */ sprsia spr_u2122__u2535_(sprtop arg0) {
        return arg0.spr_u2022_;
    }


   public static /* synthetic */ sprhla spr_u25D1__u252B_(sprtop arg0) {
      return arg0.spr_u201C_;
   }

   private com.spire.presentation.packages.sprrca spr_u257C__u2536_(com.spire.presentation.packages.sprkaq arg0) throws java.io.IOException {
      boolean recoveredValue0 = com.spire.presentation.packages.sprvqp.spr_u2102__u2536_((com.spire.presentation.packages.sprkaq)(arg0));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         com.spire.presentation.packages.sprrca recoveredValue1 = ((com.spire.presentation.packages.sprtop)(this)).spr_u258B__u2536_((long)(0L));
         return (com.spire.presentation.packages.sprrca)(recoveredValue1);
      }
      java.lang.String recoveredValue2 = "\r^\u001bX\u0005S\n";
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprdtr.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
      java.lang.String recoveredValue4 = ".)\u001b5\t=\u001f)W\u001e\u00148\u0015?\u00135\u001d";
      java.lang.String recoveredValue5 = com.spire.presentation.packages.sprlik.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
      java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprkaq)(arg0)).spr_u2540__u2533_((java.lang.String)(recoveredValue5));
      boolean recoveredValue7 = ((java.lang.String)(recoveredValue3)).equalsIgnoreCase((java.lang.String)(recoveredValue6));
      if (!((recoveredValue7 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprvqp recoveredValue8 = ((com.spire.presentation.packages.sprtop)(this)).spr_u2019_;
         com.spire.presentation.packages.sprrca recoveredValue9 = ((com.spire.presentation.packages.sprtop)(this)).spr_u3028__u2536_((com.spire.presentation.packages.sprvqp)(recoveredValue8));
         return (com.spire.presentation.packages.sprrca)(recoveredValue9);
      }
      long recoveredValue10 = com.spire.presentation.packages.sprevp.spr_u252C__u2536_((com.spire.presentation.packages.sprkaq)(arg0));
      long recoveredValue11 = recoveredValue10;
      int recoveredValue12 = (recoveredValue10 > -1L ? 1 : recoveredValue10 == -1L ? 0 : -1);
      if (!(recoveredValue12 == 0)) {
         com.spire.presentation.packages.sprrca recoveredValue13 = ((com.spire.presentation.packages.sprtop)(this)).spr_u258B__u2536_((long)(recoveredValue11));
         return (com.spire.presentation.packages.sprrca)(recoveredValue13);
      }
      com.spire.presentation.packages.sprrca recoveredValue14 = ((com.spire.presentation.packages.sprtop)(this)).spr_u2109__u252B_();
      return (com.spire.presentation.packages.sprrca)(recoveredValue14);
   }
}
