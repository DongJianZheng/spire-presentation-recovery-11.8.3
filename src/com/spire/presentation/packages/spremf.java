package com.spire.presentation.packages;

import java.io.IOException;

public final class spremf extends sprtof implements sprnl, sprjn {
   private final sprlpf spr_u2018_;
   private final byte[] spr_u2020_;
   private final byte[] spr_u2026_;
   private volatile sprqsf spr_u203C_;
   private final byte[] spr_u201D_;
   private final byte[] spr_u2031_;

   public spremf(sprunf source, sprbrf ignored) {
      this(source);
   }

   private spremf(sprunf source) {
      super(true, sprunf.spr_u00AE__u2242_(source).spr_u2579__uFEFF__u2014_());
      this.spr_u2018_ = sprunf.spr_u00AE__u2242_(source);
      if (this.spr_u2018_ == null) {
         throw new NullPointerException(sprzyo.spr_u2156__u201C_("^.\\.C<\u000er\u0013o@:B#"));
      }
      int length = this.spr_u2018_.spr_u3027__u222E_();
      byte[] encoded = sprunf.spr_u2327__u2242_(source);
      if (encoded != null) {
         int strength = this.spr_u2018_.spr_u2525__uFEFF__u2014_();
         int header = sprpxe.spr_u246B__u201D_(encoded, 0);
         if (!sprvof.spr_u2023__u2242_(strength, (long)header)) {
            throw new IllegalArgumentException(sprqog.spr_u2156__u201C_("y#t(hm\u007f8dm\u007f+0/\u007f8~)c"));
         }
         int offset = 4;
         this.spr_u2031_ = sprvof.spr_u322D__u20DF__u222F_(encoded, offset, length);
         offset += length;
         this.spr_u201D_ = sprvof.spr_u322D__u20DF__u222F_(encoded, offset, length);
         offset += length;
         this.spr_u2020_ = sprvof.spr_u322D__u20DF__u222F_(encoded, offset, length);
         offset += length;
         this.spr_u2026_ = sprvof.spr_u322D__u20DF__u222F_(encoded, offset, length);
         offset += length;
         byte[] serialized = sprvof.spr_u322D__u20DF__u222F_(encoded, offset, encoded.length - offset);
         try {
            sprqsf parsed = (sprqsf)sprvof.spr_u2157__u222E_(serialized, sprqsf.class);
            if (parsed.spr_u250D__uFEFF__u2014_() != header) {
               throw new IllegalStateException(sprzyo.spr_u2156__u201C_("]*\\&O#G5K+\u000e\rj\u001c\u000e'O<\u000e8\\ @ (\u000e&@+K7"));
            }
            this.spr_u203C_ = parsed.spr_u25CF__u222E_(this.spr_u2018_.spr_u00A7__u222F_());
            return;
         } catch (java.io.IOException error) {
            throw new IllegalArgumentException(error.getMessage(), error);
         } catch (ClassNotFoundException error) {
            throw new IllegalArgumentException(error.getMessage(), error);
         }
      }

      byte[] first = sprunf.spr_u2046__u222F_(source);
      if (first != null && first.length != length) {
         throw new IllegalArgumentException(sprqog.spr_u2156__u201C_(">y7um\u007f+0>u.b(d\u0006u4C(u)0#u(t>09\u007fmr(0(a8q!0>y7um\u007f+0)y*u>d"));
      }
      this.spr_u2031_ = first == null ? new byte[length] : first;
      byte[] second = sprunf.spr_uFE34__u2242_(source);
      if (second != null && second.length != length) {
         throw new IllegalArgumentException(sprzyo.spr_u2156__u201C_("<G5KoA)\u000e<K,\\*Z\u0004K6~\u001dho@*K+]oZ \u000e-KoK>[.Bo]&T*\u000e HoJ&I*];"));
      }
      this.spr_u201D_ = second == null ? new byte[length] : second;
      byte[] third = sprunf.spr_u21C6__u222F_(source);
      if (third != null && third.length != length) {
         throw new IllegalArgumentException(sprqog.spr_u2156__u201C_("c$j(0\"vm`8r!y.C(u)0#u(t>09\u007fmr(0(a8q!0>y7um\u007f+0)y*u>d"));
      }
      this.spr_u2020_ = third == null ? new byte[length] : third;
      byte[] fourth = sprunf.spr_u2531__u222F_(source);
      if (fourth != null && fourth.length != length) {
         throw new IllegalArgumentException(sprzyo.spr_u2156__u201C_("<G5KoA)\u000e=A Zo@*K+]oZ \u000e-KoK>[.Bo]&T*\u000e HoJ&I*];"));
      }
      this.spr_u2026_ = fourth == null ? new byte[length] : fourth;
      sprqsf parsed = sprunf.spr_u2511__u222F_(source);
      if (parsed != null) {
         this.spr_u203C_ = parsed;
      } else if (sprunf.spr_u25A6__u222E_(source) < (1 << this.spr_u2018_.spr_u2525__uFEFF__u2014_()) - 2 && third != null && first != null) {
         this.spr_u203C_ = new sprqsf(this.spr_u2018_, third, first, (sprrqf)new sprtsf().spr_u2535__u2013_(), sprunf.spr_u25A6__u222E_(source));
      } else {
         this.spr_u203C_ = new sprqsf(this.spr_u2018_, (1 << this.spr_u2018_.spr_u2525__uFEFF__u2014_()) - 1, sprunf.spr_u25A6__u222E_(source));
      }
      int version = sprunf.spr_u252E__u222F_(source);
      if (version >= 0 && version != this.spr_u203C_.spr_u2109__u222E_()) {
         throw new IllegalArgumentException(sprqog.spr_u2156__u201C_("},h\u0004~)u50>u90/e90#\u007f90?u+|(s9u)0$~mc9q9u"));
      }
   }

   public sprlpf spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2018_;
   }

   public spremf spr_u232C__u222F_/* $VF was: spr⌬∯ */() {
      synchronized (this) {
         return this.spr_u2449__uFEFF__u2014_/* $VF was: spr⑉﻿— */(1);
      }
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      synchronized (this) {
         return this.spr_u21C7_/* $VF was: spr⇇ */();
      }
   }

   public byte[] spr_u250F__u222F_/* $VF was: spr┏∯ */() {
      return sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(this.spr_u2020_);
   }

   public spremf spr_uFEFF__u2014__u2242_/* $VF was: spr﻿—≂ */() {
      synchronized (this) {
         spremf spremf;
         if (this.spr_u203C_.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() < this.spr_u203C_.spr_u2109__u222E_/* $VF was: spr℉∮ */()) {
            this.spr_u203C_ = this.spr_u203C_.spr_u2019__u222F_/* $VF was: spr’∯ */(this.spr_u2020_, this.spr_u2031_, (sprrqf)new sprtsf().spr_u2535__u2013_/* $VF was: spr┵– */());
            spremf = this;
         } else {
            spremf = this;
            this.spr_u203C_ = new sprqsf(this.spr_u2018_, this.spr_u203C_.spr_u2109__u222E_/* $VF was: spr℉∮ */(), this.spr_u203C_.spr_u2109__u222E_/* $VF was: spr℉∮ */() + 1);
         }

         return spremf;
      }
   }

   public byte[] spr_u2531__u2042_/* $VF was: spr┱⁂ */() {
      return sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(this.spr_u2026_);
   }

   public byte[] spr_u21A1__u222F_/* $VF was: spr↡∯ */() {
      return sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(this.spr_u2031_);
   }

   public int spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u203C_.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
   }

   public sprqsf spr_u224B__u222F_/* $VF was: spr≋∯ */() {
      return this.spr_u203C_;
   }

   public com.spire.presentation.packages.spremf spr_u2449__uFEFF__u2014_(int arg0) {
      if (!(arg0 >= 1)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprzyo.spr_u2156__u201C_((java.lang.String)(("M.@!A;\u000e.]$\u000e)A=\u000e.\u000e<F.\\+\u000e8G;Fo\u001eoE*W<"))))));
         throw recoveredValue3;
      }
      com.spire.presentation.packages.spremf recoveredValue64;
      com.spire.presentation.packages.spremf recoveredValue65;
      monitorExitrecoveredValue4: {
synchronized ((java.lang.Object)(this)) {
      long recoveredValue5 = (long)(arg0);
      long recoveredValue6 = ((com.spire.presentation.packages.spremf)(this)).spr_u2514__uFEFF__u2014_();
      int recoveredValue7 = (recoveredValue5 > recoveredValue6 ? 1 : recoveredValue5 == recoveredValue6 ? 0 : -1);
      if (recoveredValue7 > 0) {
         java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqog.spr_u2156__u201C_((java.lang.String)(("e>q*u\u000e\u007f8~90(h.u(t>08c,w(cmb(},y#y#w"))))));
         throw recoveredValue11;
      } else {
         com.spire.presentation.packages.sprunf recoveredValue14 = new com.spire.presentation.packages.sprunf((com.spire.presentation.packages.sprlpf)((((com.spire.presentation.packages.spremf)(this)).spr_u2018_)));
         byte[] recoveredValue15 = ((com.spire.presentation.packages.spremf)(this)).spr_u2031_;
         com.spire.presentation.packages.sprunf recoveredValue16 = ((com.spire.presentation.packages.sprunf)(recoveredValue14)).spr_u2021__u2242_((byte[])(recoveredValue15));
         byte[] recoveredValue17 = ((com.spire.presentation.packages.spremf)(this)).spr_u201D_;
         com.spire.presentation.packages.sprunf recoveredValue18 = ((com.spire.presentation.packages.sprunf)(recoveredValue16)).spr_u21C6__u2242_((byte[])(recoveredValue17));
         byte[] recoveredValue19 = ((com.spire.presentation.packages.spremf)(this)).spr_u2020_;
         com.spire.presentation.packages.sprunf recoveredValue20 = ((com.spire.presentation.packages.sprunf)(recoveredValue18)).spr_u2247__u2242_((byte[])(recoveredValue19));
         byte[] recoveredValue21 = ((com.spire.presentation.packages.spremf)(this)).spr_u2026_;
         com.spire.presentation.packages.sprunf recoveredValue22 = ((com.spire.presentation.packages.sprunf)(recoveredValue20)).spr_u2539__u222F_((byte[])(recoveredValue21));
         int recoveredValue23 = ((com.spire.presentation.packages.spremf)(this)).spr_u250D__uFEFF__u2014_();
         com.spire.presentation.packages.sprunf recoveredValue24 = ((com.spire.presentation.packages.sprunf)(recoveredValue22)).spr_u2021__u222F_((int)(recoveredValue23));
         com.spire.presentation.packages.sprqsf recoveredValue25 = ((com.spire.presentation.packages.spremf)(this)).spr_u203C_;
         com.spire.presentation.packages.sprqsf recoveredValue26 = ((com.spire.presentation.packages.spremf)(this)).spr_u203C_;
         int recoveredValue27 = ((com.spire.presentation.packages.sprqsf)(recoveredValue26)).spr_u250D__uFEFF__u2014_();
         int recoveredValue28 = (recoveredValue27 + arg0);
         int recoveredValue29 = (recoveredValue28 - 1);
         com.spire.presentation.packages.sprlpf recoveredValue30 = ((com.spire.presentation.packages.spremf)(this)).spr_u2018_;
         com.spire.presentation.packages.sprlem recoveredValue31 = ((com.spire.presentation.packages.sprlpf)(recoveredValue30)).spr_u00A7__u222F_();
         com.spire.presentation.packages.sprqsf recoveredValue32 = ((com.spire.presentation.packages.sprqsf)(recoveredValue25)).spr_u257E__u222F_((int)(recoveredValue29), (com.spire.presentation.packages.sprlem)(recoveredValue31));
         com.spire.presentation.packages.sprunf recoveredValue33 = ((com.spire.presentation.packages.sprunf)(recoveredValue24)).spr_u00AE__u222F_((com.spire.presentation.packages.sprqsf)(recoveredValue32));
         com.spire.presentation.packages.spremf recoveredValue34 = ((com.spire.presentation.packages.sprunf)(recoveredValue33)).spr_u2535__u2013_();
         com.spire.presentation.packages.spremf recoveredValue35 = recoveredValue34;
         long recoveredValue36 = (long)(arg0);
         long recoveredValue37 = ((com.spire.presentation.packages.spremf)(this)).spr_u2514__uFEFF__u2014_();
         int recoveredValue38 = (recoveredValue36 > recoveredValue37 ? 1 : recoveredValue36 == recoveredValue37 ? 0 : -1);
         if (recoveredValue38 != 0) {
            com.spire.presentation.packages.sprtsf recoveredValue40 = new com.spire.presentation.packages.sprtsf();
            com.spire.presentation.packages.spryof recoveredValue41 = ((com.spire.presentation.packages.sprtsf)(recoveredValue40)).spr_u2535__u2013_();
            com.spire.presentation.packages.sprrqf recoveredValue42 = (com.spire.presentation.packages.sprrqf)((java.lang.Object)(recoveredValue41));
            com.spire.presentation.packages.sprrqf recoveredValue43 = recoveredValue42;
            int recoveredValue44 = 0;
            int recoveredValue45 = (int)(recoveredValue44);
            int recoveredValue46 = (int)(0);
            looprecoveredValue47: while (true) {
               if (recoveredValue46 == arg0) {
                  recoveredValue64 = (com.spire.presentation.packages.spremf)(recoveredValue35);
recoveredValue65 = (com.spire.presentation.packages.spremf)(recoveredValue35);
                  break monitorExitrecoveredValue4;
               } else {
                  com.spire.presentation.packages.sprqsf recoveredValue49 = ((com.spire.presentation.packages.spremf)(this)).spr_u203C_;
                  byte[] recoveredValue50 = ((com.spire.presentation.packages.spremf)(this)).spr_u2020_;
                  byte[] recoveredValue51 = ((com.spire.presentation.packages.spremf)(this)).spr_u2031_;
                  int recoveredValue52 = recoveredValue45 + (1);
                  com.spire.presentation.packages.sprqsf recoveredValue53 = ((com.spire.presentation.packages.sprqsf)(recoveredValue49)).spr_u2019__u222F_((byte[])(recoveredValue50), (byte[])(recoveredValue51), (com.spire.presentation.packages.sprrqf)(recoveredValue43));
                  ((com.spire.presentation.packages.spremf)(this)).spr_u203C_ = recoveredValue53;
                  int recoveredValue54 = (int)(recoveredValue52);
                  int recoveredValue55 = (int)(recoveredValue52);
                  recoveredValue45 = recoveredValue54;
                  recoveredValue46 = recoveredValue55;
                  continue looprecoveredValue47;
               }
            }
         } else {
            com.spire.presentation.packages.sprqsf recoveredValue62 = new com.spire.presentation.packages.sprqsf((com.spire.presentation.packages.sprlpf)((((com.spire.presentation.packages.spremf)(this)).spr_u2018_)), (int)((((com.spire.presentation.packages.sprqsf)((((com.spire.presentation.packages.spremf)(this)).spr_u203C_))).spr_u2109__u222E_())), (int)((((((com.spire.presentation.packages.spremf)(this)).spr_u250D__uFEFF__u2014_()) + arg0))));
            ((com.spire.presentation.packages.spremf)(this)).spr_u203C_ = recoveredValue62;
            recoveredValue64 = (com.spire.presentation.packages.spremf)(recoveredValue35);
recoveredValue65 = (com.spire.presentation.packages.spremf)(recoveredValue35);
            break monitorExitrecoveredValue4;
         }
      }

      }
      }
      return (com.spire.presentation.packages.spremf)(recoveredValue65);
   }

   public long spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */() {
      synchronized (this) {
         return this.spr_u203C_.spr_u2109__u222E_/* $VF was: spr℉∮ */() - this.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() + 1;
      }
   }

   public byte[] spr_u215E__u222F_/* $VF was: spr⅞∯ */() {
      return sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(this.spr_u201D_);
   }

   /** @deprecated */
   @Override
   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      synchronized (this) {
         int i = this.spr_u2018_.spr_u3027__u222E_/* $VF was: spr〧∮ */();
         byte b0 = 4;
         int j = i;
         int k = i;
         int l = i;
         int i1 = i;
         byte[] abyte2 = new byte[b0 + j + k + l + i1];
         boolean flag = true;
         byte[] abyte = abyte2;
         int j1 = 0;
         sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u203C_.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */(), abyte, j1);
         j1 += b0;
         sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, this.spr_u2031_, j1);
         j1 += j;
         sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, this.spr_u201D_, j1);
         j1 += k;
         sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, this.spr_u2020_, j1);
         j1 += l;
         sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, this.spr_u2026_, j1);
         byte[] abyte1 = null;

         try {
            abyte1 = sprvof.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(this.spr_u203C_);
         } catch (IOException ioexception) {
            throw new RuntimeException(
               new StringBuilder()
                  .insert(0, sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\\=A=\u000e<K=G.B&T&@(\u000e-J<\u000e<Z.Z*\u0014o"))
                  .append(ioexception.getMessage())
                  .toString()
            );
         }

         return sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte, abyte1);
      }
   }
}
