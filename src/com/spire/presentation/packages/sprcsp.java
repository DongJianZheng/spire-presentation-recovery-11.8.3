package com.spire.presentation.packages;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Proxy.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

public final class sprcsp {
   private final sprjxp spr_u2019_;
   private InetSocketAddress spr_u00B6_;
   private int spr_u201C_;
   private final List<sprrgq> spr_u2018_;
   private final sprbfq spr_u2020_;
   private List<InetSocketAddress> spr_u2026_;
   private List<Proxy> spr_u203C_ = Collections.emptyList();
   private int spr_u201D_;
   private Proxy spr_u2031_;

   public boolean spr_u2505__u00AC_/* $VF was: spr┅¬ */() {
      return this.spr_u2588__u252B_/* $VF was: spr█┫ */() || this.spr_u25A6__u2536_/* $VF was: spr▦┶ */() || this.spr_u2156__u252B_/* $VF was: spr⅖┫ */();
   }

   public void spr_u258C__u2536_/* $VF was: spr▌┶ */(sprrgq sprrgq, IOException ioexception) {
      if (sprrgq.spr_u2533__u2535_/* $VF was: spr┳┵ */().type() != Type.DIRECT && this.spr_u2020_.spr_u257E__u2534_/* $VF was: spr╾┴ */() != null) {
         this.spr_u2020_
            .spr_u257E__u2534_/* $VF was: spr╾┴ */()
            .connectFailed(this.spr_u2020_.spr_u2589__u2533_/* $VF was: spr▉┳ */().spr_u201C__u2533_/* $VF was: spr“┳ */(), sprrgq.spr_u2533__u2535_/* $VF was: spr┳┵ */().address(), ioexception);
      }

      this.spr_u2019_.spr_u3027__u2535_/* $VF was: spr〧┵ */(sprrgq);
   }

   public sprrgq spr_u253A__u2536_/* $VF was: spr┺┶ */() throws IOException {
      if (!this.spr_u2588__u252B_/* $VF was: spr█┫ */()) {
         if (!this.spr_u25A6__u2536_/* $VF was: spr▦┶ */()) {
            if (!this.spr_u2156__u252B_/* $VF was: spr⅖┫ */()) {
               throw new NoSuchElementException();
            }

            return this.spr_u2531__u2536_/* $VF was: spr┱┶ */();
         }

         this.spr_u2031_ = this.spr_u2539__u2536_/* $VF was: spr┹┶ */();
      }

      this.spr_u00B6_ = this.spr_u00AE__u2536_/* $VF was: spr®┶ */();
      sprrgq sprrgq = new sprrgq(this.spr_u2020_, this.spr_u2031_, this.spr_u00B6_);
      if (this.spr_u2019_.spr_u3004__u2535_/* $VF was: spr〄┵ */(sprrgq)) {
         this.spr_u2018_.add(sprrgq);
         return this.spr_u253A__u2536_/* $VF was: spr┺┶ */();
      } else {
         return sprrgq;
      }
   }

   public static String spr_u215A__u252B_/* $VF was: spr⅚┫ */(InetSocketAddress inetsocketaddress) {
      InetAddress inetaddress;
      return (inetaddress = inetsocketaddress.getAddress()) == null ? inetsocketaddress.getHostName() : inetaddress.getHostAddress();
   }

   public sprcsp(sprbfq sprbfq, sprjxp sprjxp) {
      this.spr_u2026_ = Collections.emptyList();
      this.spr_u2018_ = new ArrayList<>();
      this.spr_u2020_ = sprbfq;
      this.spr_u2019_ = sprjxp;
      this.spr_u3027__u2536_/* $VF was: spr〧┶ */(sprbfq.spr_u2589__u2533_/* $VF was: spr▉┳ */(), sprbfq.spr_u2533__u2535_/* $VF was: spr┳┵ */());
   }

   private boolean spr_u2588__u252B_() {
      return this.spr_u201C_ < this.spr_u2026_.size();
   }

   private boolean spr_u25A6__u2536_() {
      return this.spr_u201D_ < this.spr_u203C_.size();
   }

   private boolean spr_u2156__u252B_() {
      return !this.spr_u2018_.isEmpty();
   }

   private com.spire.presentation.packages.sprrgq spr_u2531__u2536_() {
      java.util.List recoveredValue0 = this.spr_u2018_;
      java.lang.Object recoveredValue1 = ((java.util.List)(recoveredValue0)).remove((int)(0));
      com.spire.presentation.packages.sprrgq recoveredValue2 = (com.spire.presentation.packages.sprrgq)(recoveredValue1);
      return (com.spire.presentation.packages.sprrgq)(recoveredValue2);
   }

   private java.net.InetSocketAddress spr_u00AE__u2536_() throws java.io.IOException {
      boolean recoveredValue0 = this.spr_u2588__u252B_();
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.net.SocketException recoveredValue16 = new java.net.SocketException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbtaa.spr_u2156__u201C_((java.lang.String)(("\u0006mhp'w<ghv'\""))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprbfq)((((com.spire.presentation.packages.sprcsp)(this)).spr_u2020_))).spr_u252A__u2532_())))))).append((java.lang.String)((com.spire.presentation.packages.sprhdca.spr_u2156__u201C_((java.lang.String)(("\u0007TY\fT\u0015I\u0007H\u0011XTU\u001aY\u0000\u001c\u0007S\u0017W\u0011HT]\u0010X\u0006Y\u0007O\u0011ON\u001c"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprcsp)(this)).spr_u2026_)))))).toString())));
         throw recoveredValue16;
      }
      java.util.List recoveredValue17 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u2026_;
      int recoveredValue18 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u201C_;
      int recoveredValue19 = (recoveredValue18 + 1);
      ((com.spire.presentation.packages.sprcsp)(this)).spr_u201C_ = recoveredValue19;
      java.lang.Object recoveredValue20 = ((java.util.List)(recoveredValue17)).get((int)(recoveredValue18));
      java.net.InetSocketAddress recoveredValue21 = (java.net.InetSocketAddress)((java.lang.Object)(recoveredValue20));
      return (java.net.InetSocketAddress)(recoveredValue21);
   }

   private java.net.Proxy spr_u2539__u2536_() throws java.io.IOException {
      boolean recoveredValue0 = this.spr_u25A6__u2536_();
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.net.SocketException recoveredValue16 = new java.net.SocketException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbtaa.spr_u2156__u201C_((java.lang.String)(("\u0006mhp'w<ghv'\""))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprbfq)((((com.spire.presentation.packages.sprcsp)(this)).spr_u2020_))).spr_u252A__u2532_())))))).append((java.lang.String)((com.spire.presentation.packages.sprhdca.spr_u2156__u201C_((java.lang.String)(("O\u001c\u0011D\u001c]\u0001O\u0000Y\u0010\u001c\u0004N\u001bD\r\u001c\u0017S\u001aZ\u001d[\u0001N\u0015H\u001dS\u001aON\u001c"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprcsp)(this)).spr_u203C_)))))).toString())));
         throw recoveredValue16;
      }
      java.util.List recoveredValue17 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u203C_;
      int recoveredValue18 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u201D_;
      int recoveredValue19 = (recoveredValue18 + 1);
      ((com.spire.presentation.packages.sprcsp)(this)).spr_u201D_ = recoveredValue19;
      java.lang.Object recoveredValue20 = ((java.util.List)(recoveredValue17)).get((int)(recoveredValue18));
      java.net.Proxy recoveredValue21 = (java.net.Proxy)((java.lang.Object)(recoveredValue20));
      java.net.Proxy recoveredValue22 = recoveredValue21;
      this.spr_u257E__u252B_((java.net.Proxy)(recoveredValue22));
      return (java.net.Proxy)(recoveredValue22);
   }

   private void spr_u3027__u2536_(com.spire.presentation.packages.sprehq arg0, java.net.Proxy arg1) {
      if (arg1 == null) {
         java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
         ((com.spire.presentation.packages.sprcsp)(this)).spr_u203C_ = recoveredValue1;
         com.spire.presentation.packages.sprbfq recoveredValue2 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u2020_;
         java.net.ProxySelector recoveredValue3 = ((com.spire.presentation.packages.sprbfq)(recoveredValue2)).spr_u257E__u2534_();
         java.net.URI recoveredValue4 = ((com.spire.presentation.packages.sprehq)(arg0)).spr_u201C__u2533_();
         java.util.List recoveredValue5 = ((java.net.ProxySelector)(recoveredValue3)).select((java.net.URI)(recoveredValue4));
         java.util.List recoveredValue6 = recoveredValue5;
         if (recoveredValue5 == null) {
            java.util.List recoveredValue7 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u203C_;
            java.net.Proxy recoveredValue8 = java.net.Proxy.NO_PROXY;
            java.util.Set recoveredValue9 = java.util.Collections.singleton((java.lang.Object)(recoveredValue8));
            boolean recoveredValue10 = ((java.util.List)(recoveredValue7)).removeAll((java.util.Collection)(recoveredValue9));
            java.util.List recoveredValue11 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u203C_;
            java.net.Proxy recoveredValue12 = java.net.Proxy.NO_PROXY;
            boolean recoveredValue13 = ((java.util.List)(recoveredValue11)).add((java.lang.Object)(recoveredValue12));
            ((com.spire.presentation.packages.sprcsp)(this)).spr_u201D_ = 0;
            return;
         } else {
            java.util.List recoveredValue14 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u203C_;
            boolean recoveredValue15 = ((java.util.List)(recoveredValue14)).addAll((java.util.Collection)(recoveredValue6));
            java.util.List recoveredValue16 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u203C_;
            java.net.Proxy recoveredValue17 = java.net.Proxy.NO_PROXY;
            java.util.Set recoveredValue18 = java.util.Collections.singleton((java.lang.Object)(recoveredValue17));
            boolean recoveredValue19 = ((java.util.List)(recoveredValue16)).removeAll((java.util.Collection)(recoveredValue18));
            java.util.List recoveredValue20 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u203C_;
            java.net.Proxy recoveredValue21 = java.net.Proxy.NO_PROXY;
            boolean recoveredValue22 = ((java.util.List)(recoveredValue20)).add((java.lang.Object)(recoveredValue21));
            ((com.spire.presentation.packages.sprcsp)(this)).spr_u201D_ = 0;
            return;
         }
      } else {
         java.util.List recoveredValue23 = java.util.Collections.singletonList((java.lang.Object)(arg1));
         ((com.spire.presentation.packages.sprcsp)(this)).spr_u203C_ = recoveredValue23;
         ((com.spire.presentation.packages.sprcsp)(this)).spr_u201D_ = 0;
         return;
      }
   }

   private void spr_u257E__u252B_(java.net.Proxy arg0) throws java.io.IOException {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      ((com.spire.presentation.packages.sprcsp)(this)).spr_u2026_ = recoveredValue1;
      java.net.Proxy.Type recoveredValue2 = ((java.net.Proxy)(arg0)).type();
      java.net.Proxy.Type recoveredValue3 = java.net.Proxy.Type.DIRECT;
      if (((java.lang.Object)(recoveredValue2)) == ((java.lang.Object)(recoveredValue3))) {
         com.spire.presentation.packages.sprbfq recoveredValue4 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u2020_;
         java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprbfq)(recoveredValue4)).spr_u252A__u2532_();
         java.lang.String recoveredValue6 = recoveredValue5;
         com.spire.presentation.packages.sprbfq recoveredValue7 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u2020_;
         int recoveredValue8 = ((com.spire.presentation.packages.sprbfq)(recoveredValue7)).spr_u2500__u2532_();
         int recoveredValue9 = recoveredValue8;
         if (recoveredValue8 < 1) {
            java.net.SocketException recoveredValue24 = new java.net.SocketException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhdca.spr_u2156__u201C_((java.lang.String)((":STN\u001bI\u0000YTH\u001b\u001c"))))))))).append((java.lang.String)(recoveredValue6))))).append((java.lang.String)((":")))))).append((int)(recoveredValue9))))).append((java.lang.String)((com.spire.presentation.packages.sprbtaa.spr_u2156__u201C_((java.lang.String)(("s\"8m:vhk;\"'w<\"'dhp)l/g"))))))))).toString())));
            throw recoveredValue24;
         } else {
            if (!(recoveredValue9 <= 65535)) {
               java.net.SocketException recoveredValue39 = new java.net.SocketException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhdca.spr_u2156__u201C_((java.lang.String)((":STN\u001bI\u0000YTH\u001b\u001c"))))))))).append((java.lang.String)(recoveredValue6))))).append((java.lang.String)((":")))))).append((int)(recoveredValue9))))).append((java.lang.String)((com.spire.presentation.packages.sprbtaa.spr_u2156__u201C_((java.lang.String)(("s\"8m:vhk;\"'w<\"'dhp)l/g"))))))))).toString())));
               throw recoveredValue39;
            }
            java.net.Proxy.Type recoveredValue40 = ((java.net.Proxy)(arg0)).type();
            java.net.Proxy.Type recoveredValue41 = java.net.Proxy.Type.SOCKS;
            if (((java.lang.Object)(recoveredValue40)) != ((java.lang.Object)(recoveredValue41))) {
               com.spire.presentation.packages.sprbfq recoveredValue42 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u2020_;
               com.spire.presentation.packages.sprzda recoveredValue43 = ((com.spire.presentation.packages.sprbfq)(recoveredValue42)).spr_u2555__u2534_();
               java.util.List recoveredValue44 = ((com.spire.presentation.packages.sprzda)(recoveredValue43)).spr_u2121__u00A9_((java.lang.String)(recoveredValue6));
               java.util.List recoveredValue45 = recoveredValue44;
               int recoveredValue46 = 0;
               int recoveredValue47 = ((java.util.List)(recoveredValue45)).size();
               int recoveredValue48 = recoveredValue47;
               int recoveredValue49 = (int)(recoveredValue46);
               int recoveredValue50 = (int)(recoveredValue46);
               looprecoveredValue51: while (true) {
                  if (recoveredValue50 >= recoveredValue48) {
                     ((com.spire.presentation.packages.sprcsp)(this)).spr_u201C_ = 0;
                     return;
                  } else {
                     java.lang.Object recoveredValue52 = ((java.util.List)(recoveredValue45)).get((int)(recoveredValue49));
                     java.net.InetAddress recoveredValue53 = (java.net.InetAddress)((java.lang.Object)(recoveredValue52));
                     java.net.InetAddress recoveredValue54 = recoveredValue53;
                     java.util.List recoveredValue55 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u2026_;
                     int recoveredValue57;
                     java.net.InetSocketAddress recoveredValue58 = new java.net.InetSocketAddress((switch (0) { default -> {
                        recoveredValue57 = recoveredValue49 + (1);
                        yield (java.net.InetAddress)(recoveredValue54);
                     } }), (int)(recoveredValue9));
                     boolean recoveredValue59 = ((java.util.List)(recoveredValue55)).add((java.lang.Object)(recoveredValue58));
                     int recoveredValue60 = (int)(recoveredValue57);
                     int recoveredValue61 = (int)(recoveredValue57);
                     recoveredValue49 = recoveredValue60;
                     recoveredValue50 = recoveredValue61;
                     continue looprecoveredValue51;
                  }
               }
            } else {
               java.util.List recoveredValue62 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u2026_;
               java.net.InetSocketAddress recoveredValue63 = java.net.InetSocketAddress.createUnresolved((java.lang.String)(recoveredValue6), (int)(recoveredValue9));
               boolean recoveredValue64 = ((java.util.List)(recoveredValue62)).add((java.lang.Object)(recoveredValue63));
               ((com.spire.presentation.packages.sprcsp)(this)).spr_u201C_ = 0;
               return;
            }
         }
      } else {
         java.net.Proxy.Type recoveredValue65 = ((java.net.Proxy)(arg0)).type();
         java.net.Proxy.Type recoveredValue66 = java.net.Proxy.Type.SOCKS;
         if (((java.lang.Object)(recoveredValue65)) != ((java.lang.Object)(recoveredValue66))) {
            java.net.SocketAddress recoveredValue67 = ((java.net.Proxy)(arg0)).address();
            java.net.SocketAddress recoveredValue68 = recoveredValue67;
            boolean recoveredValue69 = ((java.lang.Object)(recoveredValue67) instanceof java.net.InetSocketAddress);
            if (!((recoveredValue69 ? 1 : 0) != 0)) {
               java.lang.IllegalArgumentException recoveredValue79 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbtaa.spr_u2156__u201C_((java.lang.String)(("R:m0{fc,f:g;q`+hk;\"&m<\")lhK&g<Q'a#g<C,f:g;qr\""))))))))).append((java.lang.Object)((((java.lang.Object)(recoveredValue68)).getClass())))))).toString())));
               throw recoveredValue79;
            }
            java.net.InetSocketAddress recoveredValue80 = (java.net.InetSocketAddress)((java.lang.Object)(recoveredValue68));
            java.net.InetSocketAddress recoveredValue81 = recoveredValue80;
            java.lang.String recoveredValue82 = com.spire.presentation.packages.sprcsp.spr_u215A__u252B_((java.net.InetSocketAddress)(recoveredValue80));
            java.lang.String recoveredValue83 = recoveredValue82;
            int recoveredValue84 = ((java.net.InetSocketAddress)(recoveredValue80)).getPort();
            int recoveredValue85 = recoveredValue84;
            if (recoveredValue84 < 1) {
               java.net.SocketException recoveredValue100 = new java.net.SocketException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhdca.spr_u2156__u201C_((java.lang.String)((":STN\u001bI\u0000YTH\u001b\u001c"))))))))).append((java.lang.String)(recoveredValue83))))).append((java.lang.String)((":")))))).append((int)(recoveredValue85))))).append((java.lang.String)((com.spire.presentation.packages.sprbtaa.spr_u2156__u201C_((java.lang.String)(("s\"8m:vhk;\"'w<\"'dhp)l/g"))))))))).toString())));
               throw recoveredValue100;
            } else {
               if (!(recoveredValue85 <= 65535)) {
                  java.net.SocketException recoveredValue115 = new java.net.SocketException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhdca.spr_u2156__u201C_((java.lang.String)((":STN\u001bI\u0000YTH\u001b\u001c"))))))))).append((java.lang.String)(recoveredValue83))))).append((java.lang.String)((":")))))).append((int)(recoveredValue85))))).append((java.lang.String)((com.spire.presentation.packages.sprbtaa.spr_u2156__u201C_((java.lang.String)(("s\"8m:vhk;\"'w<\"'dhp)l/g"))))))))).toString())));
                  throw recoveredValue115;
               }
               java.net.Proxy.Type recoveredValue116 = ((java.net.Proxy)(arg0)).type();
               java.net.Proxy.Type recoveredValue117 = java.net.Proxy.Type.SOCKS;
               if (((java.lang.Object)(recoveredValue116)) != ((java.lang.Object)(recoveredValue117))) {
                  com.spire.presentation.packages.sprbfq recoveredValue118 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u2020_;
                  com.spire.presentation.packages.sprzda recoveredValue119 = ((com.spire.presentation.packages.sprbfq)(recoveredValue118)).spr_u2555__u2534_();
                  java.util.List recoveredValue120 = ((com.spire.presentation.packages.sprzda)(recoveredValue119)).spr_u2121__u00A9_((java.lang.String)(recoveredValue83));
                  java.util.List recoveredValue121 = recoveredValue120;
                  int recoveredValue122 = 0;
                  int recoveredValue123 = ((java.util.List)(recoveredValue121)).size();
                  int recoveredValue124 = recoveredValue123;
                  int recoveredValue125 = (int)(recoveredValue122);
                  int recoveredValue126 = (int)(recoveredValue122);
                  looprecoveredValue127: while (true) {
                     if (recoveredValue126 >= recoveredValue124) {
                        ((com.spire.presentation.packages.sprcsp)(this)).spr_u201C_ = 0;
                        return;
                     } else {
                        java.lang.Object recoveredValue128 = ((java.util.List)(recoveredValue121)).get((int)(recoveredValue125));
                        java.net.InetAddress recoveredValue129 = (java.net.InetAddress)((java.lang.Object)(recoveredValue128));
                        java.net.InetAddress recoveredValue130 = recoveredValue129;
                        java.util.List recoveredValue131 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u2026_;
                        int recoveredValue133;
                        java.net.InetSocketAddress recoveredValue134 = new java.net.InetSocketAddress((switch (0) { default -> {
                           recoveredValue133 = recoveredValue125 + (1);
                           yield (java.net.InetAddress)(recoveredValue130);
                        } }), (int)(recoveredValue85));
                        boolean recoveredValue135 = ((java.util.List)(recoveredValue131)).add((java.lang.Object)(recoveredValue134));
                        int recoveredValue136 = (int)(recoveredValue133);
                        int recoveredValue137 = (int)(recoveredValue133);
                        recoveredValue125 = recoveredValue136;
                        recoveredValue126 = recoveredValue137;
                        continue looprecoveredValue127;
                     }
                  }
               } else {
                  java.util.List recoveredValue138 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u2026_;
                  java.net.InetSocketAddress recoveredValue139 = java.net.InetSocketAddress.createUnresolved((java.lang.String)(recoveredValue83), (int)(recoveredValue85));
                  boolean recoveredValue140 = ((java.util.List)(recoveredValue138)).add((java.lang.Object)(recoveredValue139));
                  ((com.spire.presentation.packages.sprcsp)(this)).spr_u201C_ = 0;
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.sprbfq recoveredValue141 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u2020_;
            java.lang.String recoveredValue142 = ((com.spire.presentation.packages.sprbfq)(recoveredValue141)).spr_u252A__u2532_();
            java.lang.String recoveredValue143 = recoveredValue142;
            com.spire.presentation.packages.sprbfq recoveredValue144 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u2020_;
            int recoveredValue145 = ((com.spire.presentation.packages.sprbfq)(recoveredValue144)).spr_u2500__u2532_();
            int recoveredValue146 = recoveredValue145;
            if (recoveredValue145 < 1) {
               java.net.SocketException recoveredValue161 = new java.net.SocketException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhdca.spr_u2156__u201C_((java.lang.String)((":STN\u001bI\u0000YTH\u001b\u001c"))))))))).append((java.lang.String)(recoveredValue143))))).append((java.lang.String)((":")))))).append((int)(recoveredValue146))))).append((java.lang.String)((com.spire.presentation.packages.sprbtaa.spr_u2156__u201C_((java.lang.String)(("s\"8m:vhk;\"'w<\"'dhp)l/g"))))))))).toString())));
               throw recoveredValue161;
            } else {
               if (!(recoveredValue146 <= 65535)) {
                  java.net.SocketException recoveredValue176 = new java.net.SocketException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhdca.spr_u2156__u201C_((java.lang.String)((":STN\u001bI\u0000YTH\u001b\u001c"))))))))).append((java.lang.String)(recoveredValue143))))).append((java.lang.String)((":")))))).append((int)(recoveredValue146))))).append((java.lang.String)((com.spire.presentation.packages.sprbtaa.spr_u2156__u201C_((java.lang.String)(("s\"8m:vhk;\"'w<\"'dhp)l/g"))))))))).toString())));
                  throw recoveredValue176;
               }
               java.net.Proxy.Type recoveredValue177 = ((java.net.Proxy)(arg0)).type();
               java.net.Proxy.Type recoveredValue178 = java.net.Proxy.Type.SOCKS;
               if (((java.lang.Object)(recoveredValue177)) != ((java.lang.Object)(recoveredValue178))) {
                  com.spire.presentation.packages.sprbfq recoveredValue179 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u2020_;
                  com.spire.presentation.packages.sprzda recoveredValue180 = ((com.spire.presentation.packages.sprbfq)(recoveredValue179)).spr_u2555__u2534_();
                  java.util.List recoveredValue181 = ((com.spire.presentation.packages.sprzda)(recoveredValue180)).spr_u2121__u00A9_((java.lang.String)(recoveredValue143));
                  java.util.List recoveredValue182 = recoveredValue181;
                  int recoveredValue183 = 0;
                  int recoveredValue184 = ((java.util.List)(recoveredValue182)).size();
                  int recoveredValue185 = recoveredValue184;
                  int recoveredValue186 = (int)(recoveredValue183);
                  int recoveredValue187 = (int)(recoveredValue183);
                  looprecoveredValue188: while (true) {
                     if (recoveredValue187 >= recoveredValue185) {
                        ((com.spire.presentation.packages.sprcsp)(this)).spr_u201C_ = 0;
                        return;
                     } else {
                        java.lang.Object recoveredValue189 = ((java.util.List)(recoveredValue182)).get((int)(recoveredValue186));
                        java.net.InetAddress recoveredValue190 = (java.net.InetAddress)((java.lang.Object)(recoveredValue189));
                        java.net.InetAddress recoveredValue191 = recoveredValue190;
                        java.util.List recoveredValue192 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u2026_;
                        int recoveredValue194;
                        java.net.InetSocketAddress recoveredValue195 = new java.net.InetSocketAddress((switch (0) { default -> {
                           recoveredValue194 = recoveredValue186 + (1);
                           yield (java.net.InetAddress)(recoveredValue191);
                        } }), (int)(recoveredValue146));
                        boolean recoveredValue196 = ((java.util.List)(recoveredValue192)).add((java.lang.Object)(recoveredValue195));
                        int recoveredValue197 = (int)(recoveredValue194);
                        int recoveredValue198 = (int)(recoveredValue194);
                        recoveredValue186 = recoveredValue197;
                        recoveredValue187 = recoveredValue198;
                        continue looprecoveredValue188;
                     }
                  }
               } else {
                  java.util.List recoveredValue199 = ((com.spire.presentation.packages.sprcsp)(this)).spr_u2026_;
                  java.net.InetSocketAddress recoveredValue200 = java.net.InetSocketAddress.createUnresolved((java.lang.String)(recoveredValue143), (int)(recoveredValue146));
                  boolean recoveredValue201 = ((java.util.List)(recoveredValue199)).add((java.lang.Object)(recoveredValue200));
                  ((com.spire.presentation.packages.sprcsp)(this)).spr_u201C_ = 0;
                  return;
               }
            }
         }
      }
   }
}
