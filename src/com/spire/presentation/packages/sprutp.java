package com.spire.presentation.packages;

import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.net.Proxy.Type;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocketFactory;

public final class sprutp implements sprzba {
   public Socket spr_u2122_;
   public long spr_u2021_;
   public int spr_u2022_;
   private final sprrgq spr_u00AE_;
   private static sprgaa spr_u00A9_;
   public sprsia spr_u2019_;
   public final List<Reference<spraqp>> spr_u00B6_ = new ArrayList<>();
   private static SSLSocketFactory spr_u201C_;
   public boolean spr_u2018_;
   public volatile sprxvp spr_u2020_;
   private spreeq spr_u2026_;
   public sprhla spr_u203C_;
   private sprdaq spr_u201D_;
   private Socket spr_u2031_;

   @Override
   public Socket spr_u2508__u00AE_/* $VF was: spr┈® */() {
      return this.spr_u2122_;
   }

   public boolean spr_u233A__u2536_/* $VF was: spr⌺┶ */() {
      return this.spr_u2020_ != null;
   }

   @Override
   public sprrgq spr_u2595__u00AE_/* $VF was: spr▕® */() {
      return this.spr_u00AE_;
   }

   public int spr_u201D__u2536_/* $VF was: spr”┶ */() {
      sprxvp sprxvp = this.spr_u2020_;
      return this.spr_u2020_ != null ? sprxvp.spr_u2541__u2535_/* $VF was: spr╁┵ */() : 1;
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprqrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d|0};p*z1}%"))
         .append(this.spr_u00AE_.spr_u233E__u2534_/* $VF was: spr⌾┴ */().spr_u2589__u2533_/* $VF was: spr▉┳ */().spr_u00A7__u2533_/* $VF was: spr§┳ */())
         .append(":")
         .append(this.spr_u00AE_.spr_u233E__u2534_/* $VF was: spr⌾┴ */().spr_u2589__u2533_/* $VF was: spr▉┳ */().spr_u2541__u2534_/* $VF was: spr╁┴ */())
         .append(sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */("7Ck\u0011t\u001bb^"))
         .append(this.spr_u00AE_.spr_u2533__u2535_/* $VF was: spr┳┵ */())
         .append(sprqrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("~{1`*R:w,v-`c"))
         .append(this.spr_u00AE_.spr_u2519__u2534_/* $VF was: spr┙┴ */())
         .append(sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */("Cx\nk\u000b~\u0011H\u0016r\u0017~^"))
         .append(this.spr_u2026_ != null ? this.spr_u2026_.spr_u2031__u2533_/* $VF was: spr‱┳ */() : "none")
         .append(sprqrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("3.a1g1p1\u007fc"))
         .append(this.spr_u201D_)
         .append('}')
         .toString();
   }

   @Override
   public spreeq spr_u258E__u00A9_/* $VF was: spr▎© */() {
      return this.spr_u2026_;
   }

   public sprutp(sprrgq sprrgq) {
      this.spr_u2021_ = Long.MAX_VALUE;
      this.spr_u00AE_ = sprrgq;
   }

   public boolean spr_u215E__u2536_/* $VF was: spr⅞┶ */() {
      return this.spr_u201D_ != null;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean spr_u25A0__u2536_/* $VF was: spr■┶ */(boolean i) {
      if (this.spr_u2122_.isClosed() || this.spr_u2122_.isInputShutdown() || this.spr_u2122_.isOutputShutdown()) {
         return false;
      }

      if (this.spr_u2020_ != null) {
         return true;
      }

      if (i) {
         try {
            int j = this.spr_u2122_.getSoTimeout();

            boolean flag;
            label69: {
               try {
                  this.spr_u2122_.setSoTimeout(1);
                  if (this.spr_u2019_.spr_u2550__u00A9_/* $VF was: spr═© */()) {
                     flag = false;
                     break label69;
                  }

                  flag = true;
               } catch (Throwable throwable) {
                  this.spr_u2122_.setSoTimeout(j);
                  throw throwable;
               }

               this.spr_u2122_.setSoTimeout(j);
               return flag;
            }

            this.spr_u2122_.setSoTimeout(j);
            return flag;
         } catch (SocketTimeoutException sockettimeoutexception) {
         } catch (IOException ioexception) {
            return false;
         }
      }

      return true;
   }

   @Override
   public sprdaq spr_u3004__u00A9_/* $VF was: spr〄© */() {
      return this.spr_u201D_ != null ? this.spr_u201D_ : sprdaq.spr_u2031_;
   }

   public void spr_u25A4__u2536_/* $VF was: spr▤┶ */(int i, int j, int k, List<sprtfq> list, boolean l) throws sprpsp {
      if (this.spr_u201D_ != null) {
         throw new IllegalStateException(sprcul.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002w\u0011~\u0002\u007f\u001a;\u0000t\ru\u0006x\u0017~\u0007"));
      }

      sprpsp sprpsp = null;
      sprezp sprezp = new sprezp(list);
      Proxy proxy = this.spr_u00AE_.spr_u2533__u2535_/* $VF was: spr┳┵ */();
      sprbfq sprbfq = this.spr_u00AE_.spr_u233E__u2534_/* $VF was: spr⌾┴ */();
      if (this.spr_u00AE_.spr_u233E__u2534_/* $VF was: spr⌾┴ */().spr_u201D__u2533_/* $VF was: spr”┳ */() == null && !list.contains(sprtfq.spr_u201C_)) {
         throw new sprpsp(
            new UnknownServiceException(
               new StringBuilder()
                  .insert(0, sprqrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d_\u001bR\fG\u001bK\n3=|3~+}7p?g7|030|*3-f.c1a*v:)~"))
                  .append(list)
                  .toString()
            )
         );
      }

      label53:
      while (true) {
         for (sprutp sprutp = this; sprutp.spr_u201D_ == null; sprutp = this) {
            try {
               this.spr_u2031_ = proxy.type() != Type.DIRECT && proxy.type() != Type.HTTP ? new Socket(proxy) : sprbfq.spr_u322E__u20DE__u2534_/* $VF was: spr㈮⃞┴ */().createSocket();
               this.spr_u21C6__u2536_/* $VF was: spr⇆┶ */(i, j, k, sprezp);
            } catch (IOException ioexception) {
               sprtpp.spr_u253B__u2535_/* $VF was: spr┻┵ */(this.spr_u2122_);
               sprtpp.spr_u253B__u2535_/* $VF was: spr┻┵ */(this.spr_u2031_);
               this.spr_u2122_ = null;
               this.spr_u2031_ = null;
               this.spr_u2019_ = null;
               this.spr_u203C_ = null;
               this.spr_u2026_ = null;
               this.spr_u201D_ = null;
               boolean flag;
               if (sprpsp == null) {
                  sprpsp = new sprpsp(ioexception);
                  flag = (boolean)l;
               } else {
                  sprpsp.spr_u2503__u2536_/* $VF was: spr┃┶ */(ioexception);
                  flag = (boolean)l;
               }

               if (flag && sprezp.spr_u201D__u2535_/* $VF was: spr”┵ */(ioexception)) {
                  continue label53;
               }

               throw sprpsp;
            }
         }

         return;
      }
   }

   public void spr_u2543__u00AE_/* $VF was: spr╃® */() {
      sprtpp.spr_u253B__u2535_/* $VF was: spr┻┵ */(this.spr_u2031_);
   }

   private void spr_u21C6__u2536_(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprezp arg3) throws java.io.IOException {
      java.net.Socket recoveredValue0 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2031_;
      ((java.net.Socket)(recoveredValue0)).setSoTimeout((int)(arg1));
      tryExitrecoveredValue1: {
try {
         com.spire.presentation.packages.sprlsp recoveredValue2 = com.spire.presentation.packages.sprlsp.spr_u2500_();
         java.net.Socket recoveredValue3 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2031_;
         com.spire.presentation.packages.sprrgq recoveredValue4 = ((com.spire.presentation.packages.sprutp)(this)).spr_u00AE_;
         java.net.InetSocketAddress recoveredValue5 = ((com.spire.presentation.packages.sprrgq)(recoveredValue4)).spr_u2519__u2534_();
         ((com.spire.presentation.packages.sprlsp)(recoveredValue2)).spr_u2578__u2535_((java.net.Socket)(recoveredValue3), (java.net.InetSocketAddress)(recoveredValue5), (int)(arg0));
         
         break tryExitrecoveredValue1;
      } catch (java.net.ConnectException recoveredValue7) {
         java.net.ConnectException recoveredValue18 = new java.net.ConnectException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprcul.spr_u2156__u201C_((java.lang.String)(("%z\nw\u0006\u007fCo\f;\u0000t\ru\u0006x\u0017;\u0017tC"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprrgq)((((com.spire.presentation.packages.sprutp)(this)).spr_u00AE_))).spr_u2519__u2534_())))))).toString())));
         throw recoveredValue18;
      }
      }
      java.net.Socket recoveredValue19 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2031_;
      com.spire.presentation.packages.sprrca recoveredValue20 = com.spire.presentation.packages.sprvwp.spr_uFE3C__u2536_((java.net.Socket)(recoveredValue19));
      com.spire.presentation.packages.sprsia recoveredValue21 = com.spire.presentation.packages.sprvwp.spr_u2021__u2535_((com.spire.presentation.packages.sprrca)(recoveredValue20));
      ((com.spire.presentation.packages.sprutp)(this)).spr_u2019_ = recoveredValue21;
      java.net.Socket recoveredValue22 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2031_;
      com.spire.presentation.packages.sprwda recoveredValue23 = com.spire.presentation.packages.sprvwp.spr_u244A__u2536_((java.net.Socket)(recoveredValue22));
      com.spire.presentation.packages.sprhla recoveredValue24 = com.spire.presentation.packages.sprvwp.spr_u2595__u252B_((com.spire.presentation.packages.sprwda)(recoveredValue23));
      ((com.spire.presentation.packages.sprutp)(this)).spr_u203C_ = recoveredValue24;
      com.spire.presentation.packages.sprrgq recoveredValue25 = ((com.spire.presentation.packages.sprutp)(this)).spr_u00AE_;
      com.spire.presentation.packages.sprbfq recoveredValue26 = ((com.spire.presentation.packages.sprrgq)(recoveredValue25)).spr_u233E__u2534_();
      javax.net.ssl.SSLSocketFactory recoveredValue27 = ((com.spire.presentation.packages.sprbfq)(recoveredValue26)).spr_u201D__u2533_();
      if (recoveredValue27 == null) {
         com.spire.presentation.packages.sprdaq recoveredValue28 = com.spire.presentation.packages.sprdaq.spr_u2031_;
         ((com.spire.presentation.packages.sprutp)(this)).spr_u201D_ = recoveredValue28;
         java.net.Socket recoveredValue29 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprutp)(this)).spr_u2122_ = recoveredValue29;
         com.spire.presentation.packages.sprdaq recoveredValue30 = ((com.spire.presentation.packages.sprutp)(this)).spr_u201D_;
         com.spire.presentation.packages.sprdaq recoveredValue31 = com.spire.presentation.packages.sprdaq.spr_u2026_;
         if (((java.lang.Object)(recoveredValue30)) == ((java.lang.Object)(recoveredValue31))) {
            java.net.Socket recoveredValue32 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2122_;
            ((java.net.Socket)(recoveredValue32)).setSoTimeout((int)(0));
            com.spire.presentation.packages.spraop recoveredValue34 = new com.spire.presentation.packages.spraop((boolean)(((1 & 1) != 0)));
            java.net.Socket recoveredValue35 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2122_;
            com.spire.presentation.packages.sprrgq recoveredValue36 = ((com.spire.presentation.packages.sprutp)(this)).spr_u00AE_;
            com.spire.presentation.packages.sprbfq recoveredValue37 = ((com.spire.presentation.packages.sprrgq)(recoveredValue36)).spr_u233E__u2534_();
            com.spire.presentation.packages.sprehq recoveredValue38 = ((com.spire.presentation.packages.sprbfq)(recoveredValue37)).spr_u2589__u2533_();
            java.lang.String recoveredValue39 = ((com.spire.presentation.packages.sprehq)(recoveredValue38)).spr_u00A7__u2533_();
            com.spire.presentation.packages.sprsia recoveredValue40 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2019_;
            com.spire.presentation.packages.sprhla recoveredValue41 = ((com.spire.presentation.packages.sprutp)(this)).spr_u203C_;
            com.spire.presentation.packages.spraop recoveredValue42 = ((com.spire.presentation.packages.spraop)(recoveredValue34)).spr_u252F__u2535_((java.net.Socket)(recoveredValue35), (java.lang.String)(recoveredValue39), (com.spire.presentation.packages.sprsia)(recoveredValue40), (com.spire.presentation.packages.sprhla)(recoveredValue41));
            com.spire.presentation.packages.sprdaq recoveredValue43 = ((com.spire.presentation.packages.sprutp)(this)).spr_u201D_;
            com.spire.presentation.packages.spraop recoveredValue44 = ((com.spire.presentation.packages.spraop)(recoveredValue42)).spr_u2525__u2534_((com.spire.presentation.packages.sprdaq)(recoveredValue43));
            com.spire.presentation.packages.sprxvp recoveredValue45 = ((com.spire.presentation.packages.spraop)(recoveredValue44)).spr_u2535__u2013_();
            com.spire.presentation.packages.sprxvp recoveredValue46 = recoveredValue45;
            ((com.spire.presentation.packages.sprxvp)(recoveredValue45)).spr_u2588__u2535_();
            ((com.spire.presentation.packages.sprutp)(this)).spr_u2020_ = recoveredValue45;
            return;
         } else {
            com.spire.presentation.packages.sprdaq recoveredValue47 = ((com.spire.presentation.packages.sprutp)(this)).spr_u201D_;
            com.spire.presentation.packages.sprdaq recoveredValue48 = com.spire.presentation.packages.sprdaq.spr_u203C_;
            if (((java.lang.Object)(recoveredValue47)) != ((java.lang.Object)(recoveredValue48))) {
               return;
            } else {
               java.net.Socket recoveredValue49 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2122_;
               ((java.net.Socket)(recoveredValue49)).setSoTimeout((int)(0));
               com.spire.presentation.packages.spraop recoveredValue51 = new com.spire.presentation.packages.spraop((boolean)(((1 & 1) != 0)));
               java.net.Socket recoveredValue52 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2122_;
               com.spire.presentation.packages.sprrgq recoveredValue53 = ((com.spire.presentation.packages.sprutp)(this)).spr_u00AE_;
               com.spire.presentation.packages.sprbfq recoveredValue54 = ((com.spire.presentation.packages.sprrgq)(recoveredValue53)).spr_u233E__u2534_();
               com.spire.presentation.packages.sprehq recoveredValue55 = ((com.spire.presentation.packages.sprbfq)(recoveredValue54)).spr_u2589__u2533_();
               java.lang.String recoveredValue56 = ((com.spire.presentation.packages.sprehq)(recoveredValue55)).spr_u00A7__u2533_();
               com.spire.presentation.packages.sprsia recoveredValue57 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2019_;
               com.spire.presentation.packages.sprhla recoveredValue58 = ((com.spire.presentation.packages.sprutp)(this)).spr_u203C_;
               com.spire.presentation.packages.spraop recoveredValue59 = ((com.spire.presentation.packages.spraop)(recoveredValue51)).spr_u252F__u2535_((java.net.Socket)(recoveredValue52), (java.lang.String)(recoveredValue56), (com.spire.presentation.packages.sprsia)(recoveredValue57), (com.spire.presentation.packages.sprhla)(recoveredValue58));
               com.spire.presentation.packages.sprdaq recoveredValue60 = ((com.spire.presentation.packages.sprutp)(this)).spr_u201D_;
               com.spire.presentation.packages.spraop recoveredValue61 = ((com.spire.presentation.packages.spraop)(recoveredValue59)).spr_u2525__u2534_((com.spire.presentation.packages.sprdaq)(recoveredValue60));
               com.spire.presentation.packages.sprxvp recoveredValue62 = ((com.spire.presentation.packages.spraop)(recoveredValue61)).spr_u2535__u2013_();
               com.spire.presentation.packages.sprxvp recoveredValue63 = recoveredValue62;
               ((com.spire.presentation.packages.sprxvp)(recoveredValue62)).spr_u2588__u2535_();
               ((com.spire.presentation.packages.sprutp)(this)).spr_u2020_ = recoveredValue62;
               return;
            }
         }
      } else {
         this.spr_u2522__u2536_((int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprezp)(arg3));
         com.spire.presentation.packages.sprdaq recoveredValue64 = ((com.spire.presentation.packages.sprutp)(this)).spr_u201D_;
         com.spire.presentation.packages.sprdaq recoveredValue65 = com.spire.presentation.packages.sprdaq.spr_u2026_;
         if (((java.lang.Object)(recoveredValue64)) == ((java.lang.Object)(recoveredValue65))) {
            java.net.Socket recoveredValue66 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2122_;
            ((java.net.Socket)(recoveredValue66)).setSoTimeout((int)(0));
            com.spire.presentation.packages.spraop recoveredValue68 = new com.spire.presentation.packages.spraop((boolean)(((1 & 1) != 0)));
            java.net.Socket recoveredValue69 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2122_;
            com.spire.presentation.packages.sprrgq recoveredValue70 = ((com.spire.presentation.packages.sprutp)(this)).spr_u00AE_;
            com.spire.presentation.packages.sprbfq recoveredValue71 = ((com.spire.presentation.packages.sprrgq)(recoveredValue70)).spr_u233E__u2534_();
            com.spire.presentation.packages.sprehq recoveredValue72 = ((com.spire.presentation.packages.sprbfq)(recoveredValue71)).spr_u2589__u2533_();
            java.lang.String recoveredValue73 = ((com.spire.presentation.packages.sprehq)(recoveredValue72)).spr_u00A7__u2533_();
            com.spire.presentation.packages.sprsia recoveredValue74 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2019_;
            com.spire.presentation.packages.sprhla recoveredValue75 = ((com.spire.presentation.packages.sprutp)(this)).spr_u203C_;
            com.spire.presentation.packages.spraop recoveredValue76 = ((com.spire.presentation.packages.spraop)(recoveredValue68)).spr_u252F__u2535_((java.net.Socket)(recoveredValue69), (java.lang.String)(recoveredValue73), (com.spire.presentation.packages.sprsia)(recoveredValue74), (com.spire.presentation.packages.sprhla)(recoveredValue75));
            com.spire.presentation.packages.sprdaq recoveredValue77 = ((com.spire.presentation.packages.sprutp)(this)).spr_u201D_;
            com.spire.presentation.packages.spraop recoveredValue78 = ((com.spire.presentation.packages.spraop)(recoveredValue76)).spr_u2525__u2534_((com.spire.presentation.packages.sprdaq)(recoveredValue77));
            com.spire.presentation.packages.sprxvp recoveredValue79 = ((com.spire.presentation.packages.spraop)(recoveredValue78)).spr_u2535__u2013_();
            com.spire.presentation.packages.sprxvp recoveredValue80 = recoveredValue79;
            ((com.spire.presentation.packages.sprxvp)(recoveredValue79)).spr_u2588__u2535_();
            ((com.spire.presentation.packages.sprutp)(this)).spr_u2020_ = recoveredValue79;
            return;
         } else {
            com.spire.presentation.packages.sprdaq recoveredValue81 = ((com.spire.presentation.packages.sprutp)(this)).spr_u201D_;
            com.spire.presentation.packages.sprdaq recoveredValue82 = com.spire.presentation.packages.sprdaq.spr_u203C_;
            if (((java.lang.Object)(recoveredValue81)) != ((java.lang.Object)(recoveredValue82))) {
               return;
            } else {
               java.net.Socket recoveredValue83 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2122_;
               ((java.net.Socket)(recoveredValue83)).setSoTimeout((int)(0));
               com.spire.presentation.packages.spraop recoveredValue85 = new com.spire.presentation.packages.spraop((boolean)(((1 & 1) != 0)));
               java.net.Socket recoveredValue86 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2122_;
               com.spire.presentation.packages.sprrgq recoveredValue87 = ((com.spire.presentation.packages.sprutp)(this)).spr_u00AE_;
               com.spire.presentation.packages.sprbfq recoveredValue88 = ((com.spire.presentation.packages.sprrgq)(recoveredValue87)).spr_u233E__u2534_();
               com.spire.presentation.packages.sprehq recoveredValue89 = ((com.spire.presentation.packages.sprbfq)(recoveredValue88)).spr_u2589__u2533_();
               java.lang.String recoveredValue90 = ((com.spire.presentation.packages.sprehq)(recoveredValue89)).spr_u00A7__u2533_();
               com.spire.presentation.packages.sprsia recoveredValue91 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2019_;
               com.spire.presentation.packages.sprhla recoveredValue92 = ((com.spire.presentation.packages.sprutp)(this)).spr_u203C_;
               com.spire.presentation.packages.spraop recoveredValue93 = ((com.spire.presentation.packages.spraop)(recoveredValue85)).spr_u252F__u2535_((java.net.Socket)(recoveredValue86), (java.lang.String)(recoveredValue90), (com.spire.presentation.packages.sprsia)(recoveredValue91), (com.spire.presentation.packages.sprhla)(recoveredValue92));
               com.spire.presentation.packages.sprdaq recoveredValue94 = ((com.spire.presentation.packages.sprutp)(this)).spr_u201D_;
               com.spire.presentation.packages.spraop recoveredValue95 = ((com.spire.presentation.packages.spraop)(recoveredValue93)).spr_u2525__u2534_((com.spire.presentation.packages.sprdaq)(recoveredValue94));
               com.spire.presentation.packages.sprxvp recoveredValue96 = ((com.spire.presentation.packages.spraop)(recoveredValue95)).spr_u2535__u2013_();
               com.spire.presentation.packages.sprxvp recoveredValue97 = recoveredValue96;
               ((com.spire.presentation.packages.sprxvp)(recoveredValue96)).spr_u2588__u2535_();
               ((com.spire.presentation.packages.sprutp)(this)).spr_u2020_ = recoveredValue96;
               return;
            }
         }
      }
   }

   private void spr_u2522__u2536_(int arg0, int arg1, com.spire.presentation.packages.sprezp arg2) throws java.io.IOException {
      com.spire.presentation.packages.sprrgq recoveredValue0 = ((com.spire.presentation.packages.sprutp)(this)).spr_u00AE_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprrgq)(recoveredValue0)).spr_u3028__u2535_();
      joinrecoveredValue2: {
if ((recoveredValue1 ? 1 : 0) == 0) {
         
         break joinrecoveredValue2;
      } else {
         this.spr_u2158__u252B_((int)(arg0), (int)(arg1));
         
         break joinrecoveredValue2;
      }
      }
      com.spire.presentation.packages.sprrgq recoveredValue5 = ((com.spire.presentation.packages.sprutp)(this)).spr_u00AE_;
      com.spire.presentation.packages.sprbfq recoveredValue6 = ((com.spire.presentation.packages.sprrgq)(recoveredValue5)).spr_u233E__u2534_();
      com.spire.presentation.packages.sprbfq recoveredValue7 = recoveredValue6;
      javax.net.ssl.SSLSocketFactory recoveredValue8 = ((com.spire.presentation.packages.sprbfq)(recoveredValue6)).spr_u201D__u2533_();
      javax.net.ssl.SSLSocketFactory recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 0;
      java.lang.Object recoveredValue11 = null;
      int recoveredValue12 = (int)(recoveredValue10);
      javax.net.ssl.SSLSocket recoveredValue13 = (javax.net.ssl.SSLSocket)((javax.net.ssl.SSLSocket)(recoveredValue11));
      int recoveredValue119;
      javax.net.ssl.SSLSocket recoveredValue120;
      com.spire.presentation.packages.sprtfq recoveredValue121;
      com.spire.presentation.packages.spreeq recoveredValue122;
      java.lang.String recoveredValue123;
      tryExitrecoveredValue14: {
try {
         java.net.Socket recoveredValue15 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2031_;
         java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprbfq)(recoveredValue7)).spr_u252A__u2532_();
         int recoveredValue17 = ((com.spire.presentation.packages.sprbfq)(recoveredValue7)).spr_u2500__u2532_();
         java.net.Socket recoveredValue18 = ((javax.net.ssl.SSLSocketFactory)(recoveredValue9)).createSocket((java.net.Socket)(recoveredValue15), (java.lang.String)(recoveredValue16), (int)(recoveredValue17), (boolean)(((1 & 1) != 0)));
         javax.net.ssl.SSLSocket recoveredValue19 = (javax.net.ssl.SSLSocket)((java.lang.Object)(recoveredValue18));
         javax.net.ssl.SSLSocket recoveredValue20 = recoveredValue19;
         recoveredValue13 = (javax.net.ssl.SSLSocket)(recoveredValue20);
         com.spire.presentation.packages.sprtfq recoveredValue21 = ((com.spire.presentation.packages.sprezp)(arg2)).spr_u2018__u2534_((javax.net.ssl.SSLSocket)(recoveredValue20));
         com.spire.presentation.packages.sprtfq recoveredValue22 = recoveredValue21;
         boolean recoveredValue23 = ((com.spire.presentation.packages.sprtfq)(recoveredValue21)).spr_u2013__u2533_();
         joinrecoveredValue24: {
   if ((recoveredValue23 ? 1 : 0) == 0) {
            
            break joinrecoveredValue24;
         } else {
            com.spire.presentation.packages.sprlsp recoveredValue26 = com.spire.presentation.packages.sprlsp.spr_u2500_();
            java.lang.String recoveredValue27 = ((com.spire.presentation.packages.sprbfq)(recoveredValue7)).spr_u252A__u2532_();
            java.util.List recoveredValue28 = ((com.spire.presentation.packages.sprbfq)(recoveredValue7)).spr_u2019__u2533_();
            ((com.spire.presentation.packages.sprlsp)(recoveredValue26)).spr_u2506__u2535_((javax.net.ssl.SSLSocket)(recoveredValue20), (java.lang.String)(recoveredValue27), (java.util.List)(recoveredValue28));
            
            break joinrecoveredValue24;
         }
         }
         ((javax.net.ssl.SSLSocket)(recoveredValue20)).startHandshake();
         javax.net.ssl.SSLSession recoveredValue30 = ((javax.net.ssl.SSLSocket)(recoveredValue20)).getSession();
         com.spire.presentation.packages.spreeq recoveredValue31 = com.spire.presentation.packages.spreeq.spr_u21A1__u2533_((javax.net.ssl.SSLSession)(recoveredValue30));
         com.spire.presentation.packages.spreeq recoveredValue32 = recoveredValue31;
         javax.net.ssl.HostnameVerifier recoveredValue33 = ((com.spire.presentation.packages.sprbfq)(recoveredValue7)).spr_u2522__u2533_();
         java.lang.String recoveredValue34 = ((com.spire.presentation.packages.sprbfq)(recoveredValue7)).spr_u252A__u2532_();
         javax.net.ssl.SSLSession recoveredValue35 = ((javax.net.ssl.SSLSocket)(recoveredValue20)).getSession();
         boolean recoveredValue36 = ((javax.net.ssl.HostnameVerifier)(recoveredValue33)).verify((java.lang.String)(recoveredValue34), (javax.net.ssl.SSLSession)(recoveredValue35));
         if (!((recoveredValue36 ? 1 : 0) != 0)) {
            java.util.List recoveredValue37 = ((com.spire.presentation.packages.spreeq)(recoveredValue32)).spr_u250E__u2533_();
            java.lang.Object recoveredValue38 = ((java.util.List)(recoveredValue37)).get((int)(0));
            java.security.cert.X509Certificate recoveredValue39 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue38));
            java.security.cert.X509Certificate recoveredValue40 = recoveredValue39;
            javax.net.ssl.SSLPeerUnverifiedException recoveredValue69 = new javax.net.ssl.SSLPeerUnverifiedException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqrda.spr_u2156__u201C_((java.lang.String)(("\u0016|-g0r3v~"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprbfq)(recoveredValue7)).spr_u252A__u2532_())))))).append((java.lang.String)((com.spire.presentation.packages.sprcul.spr_u2156__u201C_((java.lang.String)((";\rt\u0017;\u0015~\u0011r\u0005r\u0006\u007fY"))))))))).append((java.lang.String)((com.spire.presentation.packages.sprqrda.spr_u2156__u201C_((java.lang.String)(("\u0019~3~3=v,g7u7p?g;)~"))))))))).append((java.lang.String)((com.spire.presentation.packages.sprhyp.spr_u2026__u2533_((java.security.cert.Certificate)(recoveredValue40)))))))).append((java.lang.String)((com.spire.presentation.packages.sprcul.spr_u2156__u201C_((java.lang.String)(("i;C;C_-!C"))))))))).append((java.lang.String)((((java.security.Principal)((((java.security.cert.X509Certificate)(recoveredValue40)).getSubjectDN()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprqrda.spr_u2156__u201C_((java.lang.String)(("\u0019~3~3-f<y;p*R2g\u0010r3v-)~"))))))))).append((java.lang.Object)((com.spire.presentation.packages.spriqp.spr_u215B__u252B_((java.security.cert.X509Certificate)(recoveredValue40)))))))).toString())));
            throw recoveredValue69;
         }
         com.spire.presentation.packages.sprhyp recoveredValue70 = ((com.spire.presentation.packages.sprbfq)(recoveredValue7)).spr_u2584__u2533_();
         com.spire.presentation.packages.sprhyp recoveredValue71 = com.spire.presentation.packages.sprhyp.spr_u201D_;
         joinrecoveredValue72: {
   if (((java.lang.Object)(recoveredValue70)) == ((java.lang.Object)(recoveredValue71))) {
            
            break joinrecoveredValue72;
         } else {
            javax.net.ssl.SSLSocketFactory recoveredValue74 = ((com.spire.presentation.packages.sprbfq)(recoveredValue7)).spr_u201D__u2533_();
            com.spire.presentation.packages.sprgaa recoveredValue75 = com.spire.presentation.packages.sprutp.spr_u2102__u252B_((javax.net.ssl.SSLSocketFactory)(recoveredValue74));
            com.spire.presentation.packages.sprgaa recoveredValue76 = recoveredValue75;
            com.spire.presentation.packages.sprcxp recoveredValue78 = new com.spire.presentation.packages.sprcxp((com.spire.presentation.packages.sprgaa)(recoveredValue76));
            java.util.List recoveredValue79 = ((com.spire.presentation.packages.spreeq)(recoveredValue32)).spr_u250E__u2533_();
            java.util.List recoveredValue80 = ((com.spire.presentation.packages.sprcxp)(recoveredValue78)).spr_u2339__u2536_((java.util.List)(recoveredValue79));
            java.util.List recoveredValue81 = recoveredValue80;
            com.spire.presentation.packages.sprhyp recoveredValue82 = ((com.spire.presentation.packages.sprbfq)(recoveredValue7)).spr_u2584__u2533_();
            java.lang.String recoveredValue83 = ((com.spire.presentation.packages.sprbfq)(recoveredValue7)).spr_u252A__u2532_();
            ((com.spire.presentation.packages.sprhyp)(recoveredValue82)).spr_u2020__u2533_((java.lang.String)(recoveredValue83), (java.util.List)(recoveredValue81));
            
            break joinrecoveredValue72;
         }
         }
         boolean recoveredValue85 = ((com.spire.presentation.packages.sprtfq)(recoveredValue22)).spr_u2013__u2533_();
         java.lang.String recoveredValue91;
         joinrecoveredValue86: {
   if ((recoveredValue85 ? 1 : 0) == 0) {
            recoveredValue91 = (java.lang.String)(null);
            break joinrecoveredValue86;
         } else {
            com.spire.presentation.packages.sprlsp recoveredValue88 = com.spire.presentation.packages.sprlsp.spr_u2500_();
            java.lang.String recoveredValue89 = ((com.spire.presentation.packages.sprlsp)(recoveredValue88)).spr_uFE3C__u2534_((javax.net.ssl.SSLSocket)(recoveredValue20));
            recoveredValue91 = (java.lang.String)(recoveredValue89);
            break joinrecoveredValue86;
         }
         }
         java.lang.String recoveredValue92 = recoveredValue91;
         ((com.spire.presentation.packages.sprutp)(this)).spr_u2122_ = recoveredValue20;
         java.net.Socket recoveredValue93 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2122_;
         com.spire.presentation.packages.sprrca recoveredValue94 = com.spire.presentation.packages.sprvwp.spr_uFE3C__u2536_((java.net.Socket)(recoveredValue93));
         com.spire.presentation.packages.sprsia recoveredValue95 = com.spire.presentation.packages.sprvwp.spr_u2021__u2535_((com.spire.presentation.packages.sprrca)(recoveredValue94));
         ((com.spire.presentation.packages.sprutp)(this)).spr_u2019_ = recoveredValue95;
         java.net.Socket recoveredValue96 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2122_;
         com.spire.presentation.packages.sprwda recoveredValue97 = com.spire.presentation.packages.sprvwp.spr_u244A__u2536_((java.net.Socket)(recoveredValue96));
         com.spire.presentation.packages.sprhla recoveredValue98 = com.spire.presentation.packages.sprvwp.spr_u2595__u252B_((com.spire.presentation.packages.sprwda)(recoveredValue97));
         ((com.spire.presentation.packages.sprutp)(this)).spr_u203C_ = recoveredValue98;
         ((com.spire.presentation.packages.sprutp)(this)).spr_u2026_ = recoveredValue32;
         com.spire.presentation.packages.sprdaq recoveredValue104;
         joinrecoveredValue99: {
   if (recoveredValue92 == null) {
            com.spire.presentation.packages.sprdaq recoveredValue100 = com.spire.presentation.packages.sprdaq.spr_u2031_;
            recoveredValue104 = (com.spire.presentation.packages.sprdaq)(recoveredValue100);
            break joinrecoveredValue99;
         } else {
            com.spire.presentation.packages.sprdaq recoveredValue102 = com.spire.presentation.packages.sprdaq.spr_u251A_((java.lang.String)(recoveredValue92));
            recoveredValue104 = (com.spire.presentation.packages.sprdaq)(recoveredValue102);
            break joinrecoveredValue99;
         }
         }
         ((com.spire.presentation.packages.sprutp)(this)).spr_u201D_ = recoveredValue104;
         int recoveredValue105 = 1;
         recoveredValue12 = (int)(recoveredValue105);
         recoveredValue119 = (int)(recoveredValue105);
recoveredValue120 = (javax.net.ssl.SSLSocket)(recoveredValue20);
recoveredValue121 = (com.spire.presentation.packages.sprtfq)(recoveredValue22);
recoveredValue122 = (com.spire.presentation.packages.spreeq)(recoveredValue32);
recoveredValue123 = (java.lang.String)(recoveredValue92);
         break tryExitrecoveredValue14;
      } catch (java.lang.AssertionError recoveredValue107) {
         int recoveredValue108 = recoveredValue12;
         javax.net.ssl.SSLSocket recoveredValue109 = recoveredValue13;
         try {
            boolean recoveredValue110 = com.spire.presentation.packages.sprtpp.spr_u21A1__u2534_((java.lang.AssertionError)(recoveredValue107));
            if (!((recoveredValue110 ? 1 : 0) == 0)) {
               java.io.IOException recoveredValue112 = new java.io.IOException((java.lang.Throwable)(recoveredValue107));
               throw recoveredValue112;
            }
            throw recoveredValue107;
         } catch (java.lang.Throwable recoveredValue113) {
            if (recoveredValue109 == null) {
               if (recoveredValue108 != 0) {
                  throw recoveredValue113;
               } else {
                  com.spire.presentation.packages.sprtpp.spr_u253B__u2535_((java.net.Socket)(recoveredValue109));
                  throw recoveredValue113;
               }
            } else {
               com.spire.presentation.packages.sprlsp recoveredValue114 = com.spire.presentation.packages.sprlsp.spr_u2500_();
               ((com.spire.presentation.packages.sprlsp)(recoveredValue114)).spr_u2102__u2535_((javax.net.ssl.SSLSocket)(recoveredValue109));
               if (recoveredValue108 != 0) {
                  throw recoveredValue113;
               } else {
                  com.spire.presentation.packages.sprtpp.spr_u253B__u2535_((java.net.Socket)(recoveredValue109));
                  throw recoveredValue113;
               }
            }
         }
      } catch (java.lang.Throwable recoveredValue115) {
         int recoveredValue116 = recoveredValue12;
         javax.net.ssl.SSLSocket recoveredValue117 = recoveredValue13;
         if (recoveredValue117 == null) {
            if (recoveredValue116 != 0) {
               throw recoveredValue115;
            } else {
               com.spire.presentation.packages.sprtpp.spr_u253B__u2535_((java.net.Socket)(recoveredValue117));
               throw recoveredValue115;
            }
         } else {
            com.spire.presentation.packages.sprlsp recoveredValue118 = com.spire.presentation.packages.sprlsp.spr_u2500_();
            ((com.spire.presentation.packages.sprlsp)(recoveredValue118)).spr_u2102__u2535_((javax.net.ssl.SSLSocket)(recoveredValue117));
            if (recoveredValue116 != 0) {
               throw recoveredValue115;
            } else {
               com.spire.presentation.packages.sprtpp.spr_u253B__u2535_((java.net.Socket)(recoveredValue117));
               throw recoveredValue115;
            }
         }
      }
      }
      joinrecoveredValue124: {
if (recoveredValue120 == null) {
         
         break joinrecoveredValue124;
      } else {
         com.spire.presentation.packages.sprlsp recoveredValue126 = com.spire.presentation.packages.sprlsp.spr_u2500_();
         ((com.spire.presentation.packages.sprlsp)(recoveredValue126)).spr_u2102__u2535_((javax.net.ssl.SSLSocket)(recoveredValue120));
         
         break joinrecoveredValue124;
      }
      }
      if (!(recoveredValue119 != 0)) {
         com.spire.presentation.packages.sprtpp.spr_u253B__u2535_((java.net.Socket)(recoveredValue120));
         return;
      }
      return;
   }

   private static synchronized com.spire.presentation.packages.sprgaa spr_u2102__u252B_(javax.net.ssl.SSLSocketFactory arg0) {
      javax.net.ssl.SSLSocketFactory recoveredValue0 = com.spire.presentation.packages.sprutp.spr_u201C_;
      if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue0))) {
         com.spire.presentation.packages.sprgaa recoveredValue1 = com.spire.presentation.packages.sprutp.spr_u00A9_;
         return (com.spire.presentation.packages.sprgaa)(recoveredValue1);
      } else {
         com.spire.presentation.packages.sprlsp recoveredValue2 = com.spire.presentation.packages.sprlsp.spr_u2500_();
         javax.net.ssl.X509TrustManager recoveredValue3 = ((com.spire.presentation.packages.sprlsp)(recoveredValue2)).spr_u222F__u2534_((javax.net.ssl.SSLSocketFactory)(arg0));
         javax.net.ssl.X509TrustManager recoveredValue4 = recoveredValue3;
         com.spire.presentation.packages.sprlsp recoveredValue5 = com.spire.presentation.packages.sprlsp.spr_u2500_();
         com.spire.presentation.packages.sprgaa recoveredValue6 = ((com.spire.presentation.packages.sprlsp)(recoveredValue5)).spr_u2247__u2535_((javax.net.ssl.X509TrustManager)(recoveredValue4));
         com.spire.presentation.packages.sprutp.spr_u00A9_ = recoveredValue6;
         com.spire.presentation.packages.sprutp.spr_u201C_ = arg0;
         com.spire.presentation.packages.sprgaa recoveredValue7 = com.spire.presentation.packages.sprutp.spr_u00A9_;
         return (com.spire.presentation.packages.sprgaa)(recoveredValue7);
      }
   }

   private void spr_u2158__u252B_(int arg0, int arg1) throws java.io.IOException {
      com.spire.presentation.packages.sprecq recoveredValue0 = this.spr_u215F__u2536_();
      com.spire.presentation.packages.sprecq recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprehq recoveredValue2 = ((com.spire.presentation.packages.sprecq)(recoveredValue0)).spr_u258C__u2533_();
      com.spire.presentation.packages.sprehq recoveredValue3 = recoveredValue2;
      java.lang.StringBuilder recoveredValue5 = new java.lang.StringBuilder();
      java.lang.String recoveredValue6 = "X,U-^ OC";
      java.lang.String recoveredValue7 = com.spire.presentation.packages.sprcul.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
      java.lang.StringBuilder recoveredValue8 = ((java.lang.StringBuilder)(recoveredValue5)).insert((int)(0), (java.lang.String)(recoveredValue7));
      java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprehq)(recoveredValue3)).spr_u00A7__u2533_();
      java.lang.StringBuilder recoveredValue10 = ((java.lang.StringBuilder)(recoveredValue8)).append((java.lang.String)(recoveredValue9));
      java.lang.String recoveredValue11 = ":";
      java.lang.StringBuilder recoveredValue12 = ((java.lang.StringBuilder)(recoveredValue10)).append((java.lang.String)(recoveredValue11));
      int recoveredValue13 = ((com.spire.presentation.packages.sprehq)(recoveredValue3)).spr_u2541__u2534_();
      java.lang.StringBuilder recoveredValue14 = ((java.lang.StringBuilder)(recoveredValue12)).append((int)(recoveredValue13));
      java.lang.String recoveredValue15 = "~[\nG\u000e<o=o";
      java.lang.String recoveredValue16 = com.spire.presentation.packages.sprqrda.spr_u2156__u201C_((java.lang.String)(recoveredValue15));
      java.lang.StringBuilder recoveredValue17 = ((java.lang.StringBuilder)(recoveredValue14)).append((java.lang.String)(recoveredValue16));
      java.lang.String recoveredValue18 = ((java.lang.StringBuilder)(recoveredValue17)).toString();
      java.lang.String recoveredValue19 = recoveredValue18;
      com.spire.presentation.packages.sprecq recoveredValue20 = (com.spire.presentation.packages.sprecq)(recoveredValue1);
      looprecoveredValue21: while (true) {
         com.spire.presentation.packages.sprtop recoveredValue25 = new com.spire.presentation.packages.sprtop((com.spire.presentation.packages.spraqp)(null), (com.spire.presentation.packages.sprsia)((((com.spire.presentation.packages.sprutp)(this)).spr_u2019_)), (com.spire.presentation.packages.sprhla)((((com.spire.presentation.packages.sprutp)(this)).spr_u203C_)));
         com.spire.presentation.packages.sprtop recoveredValue26 = recoveredValue25;
         com.spire.presentation.packages.sprsia recoveredValue27 = ((com.spire.presentation.packages.sprutp)(this)).spr_u2019_;
         com.spire.presentation.packages.spratp recoveredValue28 = ((com.spire.presentation.packages.sprsia)(recoveredValue27)).spr_u2527__u00A9_();
         long recoveredValue29 = (long)(arg0);
         java.util.concurrent.TimeUnit recoveredValue30 = java.util.concurrent.TimeUnit.MILLISECONDS;
         com.spire.presentation.packages.spratp recoveredValue31 = ((com.spire.presentation.packages.spratp)(recoveredValue28)).spr_u2155__u252B_((long)(recoveredValue29), (java.util.concurrent.TimeUnit)(recoveredValue30));
         com.spire.presentation.packages.sprhla recoveredValue32 = ((com.spire.presentation.packages.sprutp)(this)).spr_u203C_;
         com.spire.presentation.packages.spratp recoveredValue33 = ((com.spire.presentation.packages.sprhla)(recoveredValue32)).spr_u2527__u00A9_();
         long recoveredValue34 = (long)(arg1);
         java.util.concurrent.TimeUnit recoveredValue35 = java.util.concurrent.TimeUnit.MILLISECONDS;
         com.spire.presentation.packages.spratp recoveredValue36 = ((com.spire.presentation.packages.spratp)(recoveredValue33)).spr_u2155__u252B_((long)(recoveredValue34), (java.util.concurrent.TimeUnit)(recoveredValue35));
         com.spire.presentation.packages.sprycq recoveredValue37 = ((com.spire.presentation.packages.sprecq)(recoveredValue20)).spr_u2546__u2533_();
         ((com.spire.presentation.packages.sprtop)(recoveredValue26)).spr_u2122__u252B_((com.spire.presentation.packages.sprycq)(recoveredValue37), (java.lang.String)(recoveredValue19));
         ((com.spire.presentation.packages.sprtop)(recoveredValue26)).spr_u2532__u00AE_();
         com.spire.presentation.packages.sprmfq recoveredValue38 = ((com.spire.presentation.packages.sprtop)(recoveredValue26)).spr_u322B__u20E1__u2536_();
         com.spire.presentation.packages.sprmfq recoveredValue39 = ((com.spire.presentation.packages.sprmfq)(recoveredValue38)).spr_u25A5__u2535_((com.spire.presentation.packages.sprecq)(recoveredValue20));
         com.spire.presentation.packages.sprkaq recoveredValue40 = ((com.spire.presentation.packages.sprmfq)(recoveredValue39)).spr_u2535__u2013_();
         com.spire.presentation.packages.sprkaq recoveredValue41 = recoveredValue40;
         long recoveredValue42 = com.spire.presentation.packages.sprevp.spr_u252C__u2536_((com.spire.presentation.packages.sprkaq)(recoveredValue40));
         long recoveredValue43 = recoveredValue42;
         int recoveredValue44 = (recoveredValue43 > -1L ? 1 : recoveredValue43 == -1L ? 0 : -1);
         long recoveredValue49;
         joinrecoveredValue45: {
   if (recoveredValue44 != 0) {
            recoveredValue49 = (long)(recoveredValue43);
            break joinrecoveredValue45;
         } else {
            long recoveredValue47 = 0L;
            recoveredValue49 = (long)(recoveredValue47);
            break joinrecoveredValue45;
         }
         }
         com.spire.presentation.packages.sprrca recoveredValue50 = ((com.spire.presentation.packages.sprtop)(recoveredValue26)).spr_u258B__u2536_((long)(recoveredValue49));
         com.spire.presentation.packages.sprrca recoveredValue51 = recoveredValue50;
         java.util.concurrent.TimeUnit recoveredValue52 = java.util.concurrent.TimeUnit.MILLISECONDS;
         boolean recoveredValue53 = com.spire.presentation.packages.sprtpp.spr_u2509__u2534_((com.spire.presentation.packages.sprrca)(recoveredValue51), (int)(2147483647), (java.util.concurrent.TimeUnit)(recoveredValue52));
         ((com.spire.presentation.packages.sprrca)(recoveredValue51)).close();
         int recoveredValue54 = ((com.spire.presentation.packages.sprkaq)(recoveredValue41)).spr_u2591__u2534_();
         switch ((int)(recoveredValue54)) {
            case 200: {
            com.spire.presentation.packages.sprutp recoveredValue55 = (com.spire.presentation.packages.sprutp)(this);
            looprecoveredValue56: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprutp recoveredValue57 = (com.spire.presentation.packages.sprutp)(recoveredValue55);
                  recoveredValue55 = recoveredValue57;
                  continue looprecoveredValue56;
               } else {
                  com.spire.presentation.packages.sprsia recoveredValue58 = ((com.spire.presentation.packages.sprutp)(recoveredValue55)).spr_u2019_;
                  com.spire.presentation.packages.sprhrp recoveredValue59 = ((com.spire.presentation.packages.sprsia)(recoveredValue58)).spr_u2476__u00AC_();
                  boolean recoveredValue60 = ((com.spire.presentation.packages.sprhrp)(recoveredValue59)).spr_u2550__u00A9_();
                  if ((recoveredValue60 ? 1 : 0) == 0) {
                     java.io.IOException recoveredValue64 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprcul.spr_u2156__u201C_((java.lang.String)(("7W0;\u0017n\ru\u0006wCy\u0016}\u0005~\u0011~\u0007;\u0017t\f;\u000ez\rbCy\u001ao\u0006hB"))))));
                     throw recoveredValue64;
                  } else {
                     com.spire.presentation.packages.sprhla recoveredValue65 = ((com.spire.presentation.packages.sprutp)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprhrp recoveredValue66 = ((com.spire.presentation.packages.sprhla)(recoveredValue65)).spr_u2476__u00AC_();
                     boolean recoveredValue67 = ((com.spire.presentation.packages.sprhrp)(recoveredValue66)).spr_u2550__u00A9_();
                     if (!((recoveredValue67 ? 1 : 0) != 0)) {
                        java.io.IOException recoveredValue71 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprcul.spr_u2156__u201C_((java.lang.String)(("7W0;\u0017n\ru\u0006wCy\u0016}\u0005~\u0011~\u0007;\u0017t\f;\u000ez\rbCy\u001ao\u0006hB"))))));
                        throw recoveredValue71;
                     }
                     return;
                  }
               }
            }
            }
            case 407: {
            com.spire.presentation.packages.sprrgq recoveredValue72 = ((com.spire.presentation.packages.sprutp)(this)).spr_u00AE_;
            com.spire.presentation.packages.sprbfq recoveredValue73 = ((com.spire.presentation.packages.sprrgq)(recoveredValue72)).spr_u233E__u2534_();
            com.spire.presentation.packages.sproga recoveredValue74 = ((com.spire.presentation.packages.sprbfq)(recoveredValue73)).spr_u2557__u2534_();
            com.spire.presentation.packages.sprrgq recoveredValue75 = ((com.spire.presentation.packages.sprutp)(this)).spr_u00AE_;
            java.net.Proxy recoveredValue76 = ((com.spire.presentation.packages.sprrgq)(recoveredValue75)).spr_u2533__u2535_();
            com.spire.presentation.packages.sprecq recoveredValue77 = com.spire.presentation.packages.sprevp.spr_u2553__u2536_((com.spire.presentation.packages.sproga)(recoveredValue74), (com.spire.presentation.packages.sprkaq)(recoveredValue41), (java.net.Proxy)(recoveredValue76));
            com.spire.presentation.packages.sprecq recoveredValue78 = recoveredValue77;
            if (recoveredValue77 == null) {
               java.io.IOException recoveredValue82 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprqrda.spr_u2156__u201C_((java.lang.String)(("\u0018r7\u007f;w~g13?f*{;}*z=r*v~d7g63.a1k'"))))));
               throw recoveredValue82;
            } else {
               com.spire.presentation.packages.sprecq recoveredValue83 = (com.spire.presentation.packages.sprecq)(recoveredValue78);
               recoveredValue20 = recoveredValue83;
               continue looprecoveredValue21;
            }
            }
            default: {
            java.io.IOException recoveredValue93 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprcul.spr_u2156__u201C_((java.lang.String)(("N\r~\u001bk\u0006x\u0017~\u0007;\u0011~\u0010k\fu\u0010~Cx\f\u007f\u0006;\u0005t\u0011; T-U&X7!C"))))))))).append((int)((((com.spire.presentation.packages.sprkaq)(recoveredValue41)).spr_u2591__u2534_())))))).toString())));
            throw recoveredValue93;
            }
         }
      }
   }

   private com.spire.presentation.packages.sprecq spr_u215F__u2536_() throws java.io.IOException {
      com.spire.presentation.packages.sprcbq recoveredValue1 = new com.spire.presentation.packages.sprcbq();
      com.spire.presentation.packages.sprrgq recoveredValue2 = ((com.spire.presentation.packages.sprutp)(this)).spr_u00AE_;
      com.spire.presentation.packages.sprbfq recoveredValue3 = ((com.spire.presentation.packages.sprrgq)(recoveredValue2)).spr_u233E__u2534_();
      com.spire.presentation.packages.sprehq recoveredValue4 = ((com.spire.presentation.packages.sprbfq)(recoveredValue3)).spr_u2589__u2533_();
      com.spire.presentation.packages.sprcbq recoveredValue5 = ((com.spire.presentation.packages.sprcbq)(recoveredValue1)).spr_u257A__u2534_((com.spire.presentation.packages.sprehq)(recoveredValue4));
      java.lang.String recoveredValue6 = "S\fh\u0017";
      java.lang.String recoveredValue7 = com.spire.presentation.packages.sprcul.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
      com.spire.presentation.packages.sprrgq recoveredValue8 = ((com.spire.presentation.packages.sprutp)(this)).spr_u00AE_;
      com.spire.presentation.packages.sprbfq recoveredValue9 = ((com.spire.presentation.packages.sprrgq)(recoveredValue8)).spr_u233E__u2534_();
      com.spire.presentation.packages.sprehq recoveredValue10 = ((com.spire.presentation.packages.sprbfq)(recoveredValue9)).spr_u2589__u2533_();
      java.lang.String recoveredValue11 = com.spire.presentation.packages.sprtpp.spr_u2511__u2535_((com.spire.presentation.packages.sprehq)(recoveredValue10));
      com.spire.presentation.packages.sprcbq recoveredValue12 = ((com.spire.presentation.packages.sprcbq)(recoveredValue5)).spr_u2500__u2534_((java.lang.String)(recoveredValue7), (java.lang.String)(recoveredValue11));
      java.lang.String recoveredValue13 = "C,|&jsP1}0v=g7|0";
      java.lang.String recoveredValue14 = com.spire.presentation.packages.sprqrda.spr_u2156__u201C_((java.lang.String)(recoveredValue13));
      java.lang.String recoveredValue15 = "P\u0006~\u00136\"w\nm\u0006";
      java.lang.String recoveredValue16 = com.spire.presentation.packages.sprcul.spr_u2156__u201C_((java.lang.String)(recoveredValue15));
      com.spire.presentation.packages.sprcbq recoveredValue17 = ((com.spire.presentation.packages.sprcbq)(recoveredValue12)).spr_u2500__u2534_((java.lang.String)(recoveredValue14), (java.lang.String)(recoveredValue16));
      java.lang.String recoveredValue18 = "F-v,>\u001ft;}*";
      java.lang.String recoveredValue19 = com.spire.presentation.packages.sprqrda.spr_u2156__u201C_((java.lang.String)(recoveredValue18));
      java.lang.String recoveredValue20 = com.spire.presentation.packages.sprxtp.spr_u2547__u2535_();
      com.spire.presentation.packages.sprcbq recoveredValue21 = ((com.spire.presentation.packages.sprcbq)(recoveredValue17)).spr_u2500__u2534_((java.lang.String)(recoveredValue19), (java.lang.String)(recoveredValue20));
      com.spire.presentation.packages.sprecq recoveredValue22 = ((com.spire.presentation.packages.sprcbq)(recoveredValue21)).spr_u2535__u2013_();
      return (com.spire.presentation.packages.sprecq)(recoveredValue22);
   }
}
