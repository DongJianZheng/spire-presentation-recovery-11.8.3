package com.spire.presentation.packages;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;

public final class spraqp {
   private boolean spr_u201C_;
   private final sprsbq spr_u2018_;
   private boolean spr_u2020_;
   private sprria spr_u2026_;
   public final sprbfq spr_u203C_;
   private sprcsp spr_u201D_;
   private sprutp spr_u2031_;

   public boolean spr_u251D__u2536_/* $VF was: spr┝┶ */(sprpsp sprpsp) {
      if (this.spr_u2031_ != null) {
         this.spr_u201D__u2535_/* $VF was: spr”┵ */(sprpsp.spr_u25A7__u2536_/* $VF was: spr▧┶ */());
      }

      return (this.spr_u201D_ == null || this.spr_u201D_.spr_u2505__u00AC_/* $VF was: spr┅¬ */()) && this.spr_u253F__u2536_/* $VF was: spr┿┶ */(sprpsp);
   }

   public sprria spr_u2579__u2536_/* $VF was: spr╹┶ */(int i, int j, int k, boolean l, boolean i1) throws sprpsp, IOException {
      try {
         sprutp sprutp;
         sprria sprria;
         spraqp spraqp;
         if ((sprutp = this.spr_u201C__u2536_/* $VF was: spr“┶ */(i, j, k, (boolean)l, (boolean)i1)).spr_u2020_ != null) {
            sprria = new sprcup(this, sprutp.spr_u2020_);
            spraqp = this;
         } else {
            sprutp.spr_u2508__u00AE_/* $VF was: spr┈® */().setSoTimeout(j);
            sprutp.spr_u2019_.spr_u2527__u00A9_/* $VF was: spr┧© */().spr_u2155__u252B_/* $VF was: spr⅕┫ */(j, TimeUnit.MILLISECONDS);
            sprutp.spr_u203C_.spr_u2527__u00A9_/* $VF was: spr┧© */().spr_u2155__u252B_/* $VF was: spr⅕┫ */(k, TimeUnit.MILLISECONDS);
            sprria = new sprtop(this, sprutp.spr_u2019_, sprutp.spr_u203C_);
            spraqp = this;
         }

         synchronized (spraqp.spr_u2018_) {
            sprutp.spr_u2022_++;
            return this.spr_u2026_ = sprria;
         }
      } catch (IOException ioexception) {
         throw new sprpsp(ioexception);
      }
   }

   public void spr_u2542__u2536_/* $VF was: spr╂┶ */() {
      this.spr_u2019__u2535_/* $VF was: spr’┵ */(true, false, true);
   }

   @Override
   public String toString() {
      return this.spr_u203C_.toString();
   }

   public void spr_u2158__u2536_/* $VF was: spr⅘┶ */() {
      this.spr_u2019__u2535_/* $VF was: spr’┵ */(true, false, false);
   }

   public void spr_u3004__u2536_/* $VF was: spr〄┶ */(sprutp sprutp) {
      sprutp.spr_u00B6_.add(new WeakReference<>(this));
   }

   public void spr_u2543__u00AE_/* $VF was: spr╃® */() {
      sprria sprria;
      sprutp sprutp;
      synchronized (this.spr_u2018_) {
         this.spr_u2020_ = true;
         sprria = this.spr_u2026_;
         sprutp = this.spr_u2031_;
      }

      if (sprria != null) {
         sprria.spr_u2543__u00AE_/* $VF was: spr╃® */();
      } else {
         if (sprutp != null) {
            sprutp.spr_u2543__u00AE_/* $VF was: spr╃® */();
         }
      }
   }

   public sprria spr_u3020__u2536_/* $VF was: spr〠┶ */() {
      synchronized (this.spr_u2018_) {
         return this.spr_u2026_;
      }
   }

   public spraqp(sprsbq sprsbq, sprbfq sprbfq) {
      this.spr_u2018_ = sprsbq;
      this.spr_u203C_ = sprbfq;
   }

   public void spr_u251C__u252B_/* $VF was: spr├┫ */() {
      this.spr_u2019__u2535_/* $VF was: spr’┵ */(false, true, false);
   }

   public void spr_u2595__u2536_/* $VF was: spr▕┶ */(sprria sprria) {
      synchronized (this.spr_u2018_) {
         if (sprria == null || sprria != this.spr_u2026_) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprqtha.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u007f$b7s1ct"))
                  .append(this.spr_u2026_)
                  .append(sprzdq.spr_u2156__u201C_/* $VF was: spr⅖“ */(";@nV;UzQ;"))
                  .append(sprria)
                  .toString()
            );
         }
      }

      this.spr_u2019__u2535_/* $VF was: spr’┵ */(false, false, true);
   }

   public boolean spr_u2546__u2536_/* $VF was: spr╆┶ */(IOException ioexception, sprwda sprwda) {
      if (this.spr_u2031_ != null) {
         int i = this.spr_u2031_.spr_u2022_;
         this.spr_u201D__u2535_/* $VF was: spr”┵ */(ioexception);
         if (i == 1) {
            return false;
         }
      }

      boolean flag = sprwda == null || sprwda instanceof sprhtp;
      return (this.spr_u201D_ == null || this.spr_u201D_.spr_u2505__u00AC_/* $VF was: spr┅¬ */()) && this.spr_u00AC__u2535_/* $VF was: spr¬┵ */(ioexception) && flag;
   }

   public synchronized sprutp spr_u2447__u00AE_/* $VF was: spr⑇® */() {
      return this.spr_u2031_;
   }

   private void spr_u2019__u2535_(boolean arg0, boolean arg1, boolean arg2) {
      sprutp var4 = null;
      synchronized(this.spr_u2018_) {
         if (arg2) {
            this.spr_u2026_ = null;
         }

         if (arg1) {
            this.spr_u201C_ = true;
         }

         if (this.spr_u2031_ != null) {
            if (arg0) {
               this.spr_u2031_.spr_u2018_ = true;
            }

            if (this.spr_u2026_ == null && (this.spr_u201C_ || this.spr_u2031_.spr_u2018_)) {
               this.spr_u25CD__u252B_(this.spr_u2031_);
               if (this.spr_u2031_.spr_u2022_ > 0) {
                  this.spr_u201D_ = null;
               }

               if (this.spr_u2031_.spr_u00B6_.isEmpty()) {
                  this.spr_u2031_.spr_u2021_ = System.nanoTime();
                  if (sprlyp.spr_u201D_.spr_u258F__u2534_(this.spr_u2018_, this.spr_u2031_)) {
                     var4 = this.spr_u2031_;
                  }
               }

               this.spr_u2031_ = null;
            }
         }
      }

      if (var4 != null) {
         sprtpp.spr_u253B__u2535_(var4.spr_u2508__u00AE_());
      }

   }

   private void spr_u201D__u2535_(IOException arg0) {
      sprsbq var2;
      synchronized(var2 = this.spr_u2018_) {
         sprsbq var10000;
         label24: {
            if (this.spr_u201D_ != null) {
               if (this.spr_u2031_.spr_u2022_ == 0) {
                  sprrgq var3 = this.spr_u2031_.spr_u2595__u00AE_();
                  this.spr_u201D_.spr_u258C__u2536_(var3, arg0);
                  var10000 = var2;
                  break label24;
               }

               this.spr_u201D_ = null;
            }

            var10000 = var2;
         }

      }

      this.spr_u2542__u2536_();
   }

   private boolean spr_u00AC__u2535_(java.io.IOException arg0) {
      boolean recoveredValue0 = (arg0 instanceof java.net.ProtocolException);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = (arg0 instanceof java.io.InterruptedIOException);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            return ((1 & 1) != 0);
         } else {
            return ((0 & 1) != 0);
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private boolean spr_u253F__u2536_(com.spire.presentation.packages.sprpsp arg0) {
      java.io.IOException recoveredValue0 = ((com.spire.presentation.packages.sprpsp)(arg0)).spr_u25A7__u2536_();
      java.io.IOException recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = (recoveredValue0 instanceof java.net.ProtocolException);
      if ((recoveredValue2 ? 1 : 0) == 0) {
         boolean recoveredValue3 = (recoveredValue1 instanceof java.io.InterruptedIOException);
         if ((recoveredValue3 ? 1 : 0) == 0) {
            boolean recoveredValue4 = (recoveredValue1 instanceof javax.net.ssl.SSLHandshakeException);
            if ((recoveredValue4 ? 1 : 0) == 0) {
               boolean recoveredValue5 = (recoveredValue1 instanceof javax.net.ssl.SSLPeerUnverifiedException);
               if ((recoveredValue5 ? 1 : 0) == 0) {
                  return ((1 & 1) != 0);
               } else {
                  return ((0 & 1) != 0);
               }
            } else {
               java.lang.Throwable recoveredValue6 = ((java.io.IOException)(recoveredValue1)).getCause();
               boolean recoveredValue7 = (recoveredValue6 instanceof java.security.cert.CertificateException);
               if ((recoveredValue7 ? 1 : 0) == 0) {
                  boolean recoveredValue8 = (recoveredValue1 instanceof javax.net.ssl.SSLPeerUnverifiedException);
                  if ((recoveredValue8 ? 1 : 0) == 0) {
                     return ((1 & 1) != 0);
                  } else {
                     return ((0 & 1) != 0);
                  }
               } else {
                  return ((0 & 1) != 0);
               }
            }
         } else {
            boolean recoveredValue9 = (recoveredValue1 instanceof java.net.SocketTimeoutException);
            return recoveredValue9;
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private void spr_u25CD__u252B_(com.spire.presentation.packages.sprutp arg0) {
      int recoveredValue0 = 0;
      java.util.List recoveredValue1 = ((com.spire.presentation.packages.sprutp)(arg0)).spr_u00B6_;
      int recoveredValue2 = ((java.util.List)(recoveredValue1)).size();
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue0);
      int recoveredValue5 = (int)(recoveredValue0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= recoveredValue3) {
            java.lang.IllegalStateException recoveredValue8 = new java.lang.IllegalStateException();
            throw recoveredValue8;
         } else {
            java.util.List recoveredValue9 = ((com.spire.presentation.packages.sprutp)(arg0)).spr_u00B6_;
            java.lang.Object recoveredValue10 = ((java.util.List)(recoveredValue9)).get((int)(recoveredValue4));
            java.lang.ref.Reference recoveredValue11 = (java.lang.ref.Reference)(recoveredValue10);
            java.lang.Object recoveredValue12 = ((java.lang.ref.Reference)(recoveredValue11)).get();
            if (((java.lang.Object)(recoveredValue12)) != ((java.lang.Object)(this))) {
               int recoveredValue13 = recoveredValue4 + (1);
               int recoveredValue14 = (int)(recoveredValue13);
               int recoveredValue15 = (int)(recoveredValue13);
               recoveredValue4 = recoveredValue14;
               recoveredValue5 = recoveredValue15;
               continue looprecoveredValue6;
            } else {
               java.util.List recoveredValue16 = ((com.spire.presentation.packages.sprutp)(arg0)).spr_u00B6_;
               java.lang.Object recoveredValue17 = ((java.util.List)(recoveredValue16)).remove((int)(recoveredValue4));
               return;
            }
         }
      }
   }

   private com.spire.presentation.packages.sprutp spr_u201C__u2536_(int arg0, int arg1, int arg2, boolean arg3, boolean arg4) throws java.io.IOException, com.spire.presentation.packages.sprpsp {
      com.spire.presentation.packages.spraqp recoveredValue0 = (com.spire.presentation.packages.spraqp)(this);
      looprecoveredValue1: while (true) {
         com.spire.presentation.packages.sprutp recoveredValue2 = recoveredValue0.spr_u258D__u252B_((int)(arg0), (int)(arg1), (int)(arg2), (boolean)(arg3));
         com.spire.presentation.packages.sprutp recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.sprsbq recoveredValue4 = ((com.spire.presentation.packages.spraqp)(this)).spr_u2018_;
         com.spire.presentation.packages.sprsbq recoveredValue5 = recoveredValue4;
         monitorExitrecoveredValue6: {
   monitorExitrecoveredValue7: {
   synchronized ((java.lang.Object)(recoveredValue4)) {
         int recoveredValue8 = ((com.spire.presentation.packages.sprutp)(recoveredValue3)).spr_u2022_;
         if (!(recoveredValue8 != 0)) {
            
            break monitorExitrecoveredValue6;
         }
         
         break monitorExitrecoveredValue7;
   
         }
         }
         boolean recoveredValue11 = ((com.spire.presentation.packages.sprutp)(recoveredValue3)).spr_u25A0__u2536_((boolean)(arg4));
         if (!((recoveredValue11 ? 1 : 0) == 0)) {
            return (com.spire.presentation.packages.sprutp)(recoveredValue3);
         }
         ((com.spire.presentation.packages.spraqp)(this)).spr_u2542__u2536_();
         com.spire.presentation.packages.spraqp recoveredValue12 = (com.spire.presentation.packages.spraqp)(this);
         recoveredValue0 = recoveredValue12;
         continue looprecoveredValue1;
   
         }
         return (com.spire.presentation.packages.sprutp)(recoveredValue3);
      }
   }

   private com.spire.presentation.packages.sprutp spr_u258D__u252B_(int arg0, int arg1, int arg2, boolean arg3) throws java.io.IOException, com.spire.presentation.packages.sprpsp {
      com.spire.presentation.packages.sprsbq recoveredValue0 = ((com.spire.presentation.packages.spraqp)(this)).spr_u2018_;
      com.spire.presentation.packages.sprsbq recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprutp recoveredValue50;
      com.spire.presentation.packages.sprutp recoveredValue51;
      com.spire.presentation.packages.sprutp recoveredValue52;
      com.spire.presentation.packages.sprutp recoveredValue53;
      com.spire.presentation.packages.sprutp recoveredValue54;
      com.spire.presentation.packages.sprutp recoveredValue55;
      com.spire.presentation.packages.sprutp recoveredValue56;
      monitorExitrecoveredValue2: {
monitorExitrecoveredValue3: {
monitorExitrecoveredValue4: {
synchronized ((java.lang.Object)(recoveredValue0)) {
      boolean recoveredValue5 = ((com.spire.presentation.packages.spraqp)(this)).spr_u201C_;
      if (!((recoveredValue5 ? 1 : 0) == 0)) {
         java.lang.IllegalStateException recoveredValue9 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprqtha.spr_u2156__u201C_((java.lang.String)(("u1k1f'b0"))))));
         throw recoveredValue9;
      }
      com.spire.presentation.packages.sprria recoveredValue10 = ((com.spire.presentation.packages.spraqp)(this)).spr_u2026_;
      if (!(recoveredValue10 == null)) {
         java.lang.IllegalStateException recoveredValue14 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprzdq.spr_u2156__u201C_((java.lang.String)(("QoP~Cv\u0002:\u001f;LnNw"))))));
         throw recoveredValue14;
      }
      boolean recoveredValue15 = ((com.spire.presentation.packages.spraqp)(this)).spr_u2020_;
      if (!((recoveredValue15 ? 1 : 0) == 0)) {
         java.io.IOException recoveredValue19 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprqtha.spr_u2156__u201C_((java.lang.String)(("D5i7b8b0"))))));
         throw recoveredValue19;
      }
      com.spire.presentation.packages.sprutp recoveredValue20 = ((com.spire.presentation.packages.spraqp)(this)).spr_u2031_;
      com.spire.presentation.packages.sprutp recoveredValue21 = recoveredValue20;
      if (recoveredValue20 == null) {
         com.spire.presentation.packages.sprlyp recoveredValue22 = com.spire.presentation.packages.sprlyp.spr_u201D_;
         com.spire.presentation.packages.sprsbq recoveredValue23 = ((com.spire.presentation.packages.spraqp)(this)).spr_u2018_;
         com.spire.presentation.packages.sprbfq recoveredValue24 = ((com.spire.presentation.packages.spraqp)(this)).spr_u203C_;
         com.spire.presentation.packages.sprutp recoveredValue25 = ((com.spire.presentation.packages.sprlyp)(recoveredValue22)).spr_u2523__u2533_((com.spire.presentation.packages.sprsbq)(recoveredValue23), (com.spire.presentation.packages.sprbfq)(recoveredValue24), (com.spire.presentation.packages.spraqp)(this));
         com.spire.presentation.packages.sprutp recoveredValue26 = recoveredValue25;
         if (!(recoveredValue25 == null)) {
            ((com.spire.presentation.packages.spraqp)(this)).spr_u2031_ = recoveredValue26;
            recoveredValue52 = (com.spire.presentation.packages.sprutp)(recoveredValue21);
recoveredValue53 = (com.spire.presentation.packages.sprutp)(recoveredValue26);
recoveredValue54 = (com.spire.presentation.packages.sprutp)(recoveredValue26);
            break monitorExitrecoveredValue3;
         }
         com.spire.presentation.packages.sprcsp recoveredValue28 = ((com.spire.presentation.packages.spraqp)(this)).spr_u201D_;
         if (recoveredValue28 != null) {
            recoveredValue55 = (com.spire.presentation.packages.sprutp)(recoveredValue21);
recoveredValue56 = (com.spire.presentation.packages.sprutp)(recoveredValue26);
            break monitorExitrecoveredValue4;
         } else {
            com.spire.presentation.packages.sprcsp recoveredValue33 = new com.spire.presentation.packages.sprcsp((com.spire.presentation.packages.sprbfq)((((com.spire.presentation.packages.spraqp)(this)).spr_u203C_)), (com.spire.presentation.packages.sprjxp)((this.spr_u2528__u2536_())));
            ((com.spire.presentation.packages.spraqp)(this)).spr_u201D_ = recoveredValue33;
            recoveredValue55 = (com.spire.presentation.packages.sprutp)(recoveredValue21);
recoveredValue56 = (com.spire.presentation.packages.sprutp)(recoveredValue26);
            break monitorExitrecoveredValue4;
         }
      } else {
         boolean recoveredValue35 = ((com.spire.presentation.packages.sprutp)(recoveredValue21)).spr_u2018_;
         if (!((recoveredValue35 ? 1 : 0) != 0)) {
            recoveredValue50 = (com.spire.presentation.packages.sprutp)(recoveredValue21);
recoveredValue51 = (com.spire.presentation.packages.sprutp)(recoveredValue21);
            break monitorExitrecoveredValue2;
         }
         com.spire.presentation.packages.sprlyp recoveredValue37 = com.spire.presentation.packages.sprlyp.spr_u201D_;
         com.spire.presentation.packages.sprsbq recoveredValue38 = ((com.spire.presentation.packages.spraqp)(this)).spr_u2018_;
         com.spire.presentation.packages.sprbfq recoveredValue39 = ((com.spire.presentation.packages.spraqp)(this)).spr_u203C_;
         com.spire.presentation.packages.sprutp recoveredValue40 = ((com.spire.presentation.packages.sprlyp)(recoveredValue37)).spr_u2523__u2533_((com.spire.presentation.packages.sprsbq)(recoveredValue38), (com.spire.presentation.packages.sprbfq)(recoveredValue39), (com.spire.presentation.packages.spraqp)(this));
         com.spire.presentation.packages.sprutp recoveredValue41 = recoveredValue40;
         if (!(recoveredValue40 == null)) {
            ((com.spire.presentation.packages.spraqp)(this)).spr_u2031_ = recoveredValue41;
            recoveredValue52 = (com.spire.presentation.packages.sprutp)(recoveredValue21);
recoveredValue53 = (com.spire.presentation.packages.sprutp)(recoveredValue41);
recoveredValue54 = (com.spire.presentation.packages.sprutp)(recoveredValue41);
            break monitorExitrecoveredValue3;
         }
         com.spire.presentation.packages.sprcsp recoveredValue43 = ((com.spire.presentation.packages.spraqp)(this)).spr_u201D_;
         if (recoveredValue43 != null) {
            recoveredValue55 = (com.spire.presentation.packages.sprutp)(recoveredValue21);
recoveredValue56 = (com.spire.presentation.packages.sprutp)(recoveredValue41);
            break monitorExitrecoveredValue4;
         } else {
            com.spire.presentation.packages.sprcsp recoveredValue48 = new com.spire.presentation.packages.sprcsp((com.spire.presentation.packages.sprbfq)((((com.spire.presentation.packages.spraqp)(this)).spr_u203C_)), (com.spire.presentation.packages.sprjxp)((this.spr_u2528__u2536_())));
            ((com.spire.presentation.packages.spraqp)(this)).spr_u201D_ = recoveredValue48;
            recoveredValue55 = (com.spire.presentation.packages.sprutp)(recoveredValue21);
recoveredValue56 = (com.spire.presentation.packages.sprutp)(recoveredValue41);
            break monitorExitrecoveredValue4;
         }
      }

      }
      }
      com.spire.presentation.packages.sprcsp recoveredValue57 = ((com.spire.presentation.packages.spraqp)(this)).spr_u201D_;
      com.spire.presentation.packages.sprrgq recoveredValue58 = ((com.spire.presentation.packages.sprcsp)(recoveredValue57)).spr_u253A__u2536_();
      com.spire.presentation.packages.sprrgq recoveredValue59 = recoveredValue58;
      com.spire.presentation.packages.sprutp recoveredValue61 = new com.spire.presentation.packages.sprutp((com.spire.presentation.packages.sprrgq)(recoveredValue59));
      com.spire.presentation.packages.sprutp recoveredValue62 = recoveredValue61;
      ((com.spire.presentation.packages.spraqp)(this)).spr_u3004__u2536_((com.spire.presentation.packages.sprutp)(recoveredValue62));
      com.spire.presentation.packages.sprsbq recoveredValue63 = ((com.spire.presentation.packages.spraqp)(this)).spr_u2018_;
      com.spire.presentation.packages.sprsbq recoveredValue64 = recoveredValue63;
      monitorExitrecoveredValue65: {
synchronized ((java.lang.Object)(recoveredValue63)) {
      com.spire.presentation.packages.sprlyp recoveredValue66 = com.spire.presentation.packages.sprlyp.spr_u201D_;
      com.spire.presentation.packages.sprsbq recoveredValue67 = ((com.spire.presentation.packages.spraqp)(this)).spr_u2018_;
      ((com.spire.presentation.packages.sprlyp)(recoveredValue66)).spr_u2586__u2533_((com.spire.presentation.packages.sprsbq)(recoveredValue67), (com.spire.presentation.packages.sprutp)(recoveredValue62));
      ((com.spire.presentation.packages.spraqp)(this)).spr_u2031_ = recoveredValue62;
      boolean recoveredValue68 = ((com.spire.presentation.packages.spraqp)(this)).spr_u2020_;
      if (!((recoveredValue68 ? 1 : 0) == 0)) {
         java.io.IOException recoveredValue72 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprzdq.spr_u2156__u201C_((java.lang.String)(("azLxGwG\u007f"))))));
         throw recoveredValue72;
      }
      
      break monitorExitrecoveredValue65;

      }
      }
      com.spire.presentation.packages.sprbfq recoveredValue74 = ((com.spire.presentation.packages.spraqp)(this)).spr_u203C_;
      java.util.List recoveredValue75 = ((com.spire.presentation.packages.sprbfq)(recoveredValue74)).spr_u252C__u2533_();
      ((com.spire.presentation.packages.sprutp)(recoveredValue62)).spr_u25A4__u2536_((int)(arg0), (int)(arg1), (int)(arg2), (java.util.List)(recoveredValue75), (boolean)(arg3));
      com.spire.presentation.packages.sprjxp recoveredValue76 = this.spr_u2528__u2536_();
      com.spire.presentation.packages.sprrgq recoveredValue77 = ((com.spire.presentation.packages.sprutp)(recoveredValue62)).spr_u2595__u00AE_();
      ((com.spire.presentation.packages.sprjxp)(recoveredValue76)).spr_u252B__u2535_((com.spire.presentation.packages.sprrgq)(recoveredValue77));
      return (com.spire.presentation.packages.sprutp)(recoveredValue62);

      }
      return (com.spire.presentation.packages.sprutp)(recoveredValue54);

      }
      return (com.spire.presentation.packages.sprutp)(recoveredValue51);

   }

   private com.spire.presentation.packages.sprjxp spr_u2528__u2536_() {
      com.spire.presentation.packages.sprlyp recoveredValue0 = com.spire.presentation.packages.sprlyp.spr_u201D_;
      com.spire.presentation.packages.sprsbq recoveredValue1 = ((com.spire.presentation.packages.spraqp)(this)).spr_u2018_;
      com.spire.presentation.packages.sprjxp recoveredValue2 = ((com.spire.presentation.packages.sprlyp)(recoveredValue0)).spr_u21AE__u2533_((com.spire.presentation.packages.sprsbq)(recoveredValue1));
      return (com.spire.presentation.packages.sprjxp)(recoveredValue2);
   }
}
