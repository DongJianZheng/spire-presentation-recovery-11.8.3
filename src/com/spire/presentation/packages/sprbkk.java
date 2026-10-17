package com.spire.presentation.packages;

import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import javax.net.ssl.KeyManager;
import javax.net.ssl.X509TrustManager;

public class sprbkk extends sprypk {
   public int spr_u00B6_;
   public spryz spr_u201C_ = new sprink(null);
   public spres spr_u2018_;
   public Long spr_u2020_;
   public sprsy spr_u2026_;
   public spryjk spr_u203C_;
   public Set<String> spr_u201D_;
   public boolean spr_u2031_;

   public sprbkk spr_u2533__u2440_/* $VF was: spr┳⑀ */(Provider provider) {
      if (this.spr_u2026_ != null) {
         throw new IllegalStateException(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("A}qywf2Tsqf}`k2Q`wsf}`2esa2vwt{|wv2{|2fzw2q}|af`gqf}`<"));
      }

      this.spr_u203C_.spr_u2533__u2440_/* $VF was: spr┳⑀ */(provider);
      return this;
   }

   public sprbkk(String s, int i, X509TrustManager x509trustmanager) {
      super(s + ":" + i);
      this.spr_u00B6_ = 0;
      this.spr_u201D_ = new HashSet<>();
      this.spr_u2031_ = true;
      this.spr_u203C_ = new spryjk(x509trustmanager);
   }

   public sprbkk spr_u2512__u2440_/* $VF was: spr┒⑀ */(String s) {
      if (this.spr_u2026_ != null) {
         throw new IllegalStateException(sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r;=?; ~\u0012?7*;,-~\u0017,1? 1&~#?'~0;27:;0~=0t*<;t=;0'*&+7*;,z"));
      }

      this.spr_u203C_.spr_u2512__u2440_/* $VF was: spr┒⑀ */(s);
      return this;
   }

   public sprbkk spr_u252E__u2446_/* $VF was: spr┮⑆ */(int i) {
      this.spr_u00B6_ = i;
      return this;
   }

   public sprbkk(String s) {
      super(s);
      this.spr_u00B6_ = 0;
      this.spr_u201D_ = new HashSet<>();
      this.spr_u2031_ = true;
      this.spr_u203C_ = new spryjk(sprjkk.spr_u252D__u2446_/* $VF was: spr┭⑆ */());
   }

   public sprbkk spr_u2543__u2446_/* $VF was: spr╃⑆ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
      return this;
   }

   public sprbkk spr_u250D__u2446_/* $VF was: spr┍⑆ */(String[] astring) {
      this.spr_u201D_.addAll(Arrays.asList(astring));
      return this;
   }

   public sprbkk spr_u2155__u2444_/* $VF was: spr⅕⑄ */(spres spres) {
      this.spr_u2018_ = spres;
      return this;
   }

   public sprbkk spr_u2539__u2446_/* $VF was: spr┹⑆ */(long i) {
      this.spr_u2020_ = i;
      return this;
   }

   public sprbkk(String s, sprsy sprsy) {
      super(s);
      this.spr_u00B6_ = 0;
      this.spr_u201D_ = new HashSet<>();
      this.spr_u2031_ = true;
      if (sprsy == null) {
         throw new NullPointerException(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\}2a}qywf2tsqf}`k2q`wsf}`<"));
      }

      this.spr_u2026_ = sprsy;
   }

   public sprbkk spr_u2540__u2440_/* $VF was: spr╀⑀ */(KeyManager[] akeymanager) {
      if (this.spr_u2026_ != null) {
         throw new IllegalStateException(sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r;=?; ~\u0012?7*;,-~\u0017,1? 1&~#?'~0;27:;0~=0t*<;t=;0'*&+7*;,z"));
      }

      this.spr_u203C_.spr_u2540__u2440_/* $VF was: spr╀⑀ */(akeymanager);
      return this;
   }

   public sprbkk(String s, X509TrustManager[] ax509trustmanager) {
      super(s);
      this.spr_u00B6_ = 0;
      this.spr_u201D_ = new HashSet<>();
      this.spr_u2031_ = true;
      this.spr_u203C_ = new spryjk(ax509trustmanager);
   }

   public sprbkk(String s, X509TrustManager x509trustmanager) {
      super(s);
      this.spr_u00B6_ = 0;
      this.spr_u201D_ = new HashSet<>();
      this.spr_u2031_ = true;
      this.spr_u203C_ = new spryjk(x509trustmanager);
   }

   public sprbkk(String s, int i, sprsy sprsy) {
      super(s + ":" + i);
      this.spr_u00B6_ = 0;
      this.spr_u201D_ = new HashSet<>();
      this.spr_u2031_ = true;
      if (sprsy == null) {
         throw new NullPointerException(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\}2a}qywf2tsqf}`k2q`wsf}`<"));
      }

      this.spr_u2026_ = sprsy;
   }

   public sprbkk spr_u2516__u2440_/* $VF was: spr┖⑀ */(SecureRandom securerandom) {
      if (this.spr_u2026_ != null) {
         throw new IllegalStateException(sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r;=?; ~\u0012?7*;,-~\u0017,1? 1&~#?'~0;27:;0~=0t*<;t=;0'*&+7*;,z"));
      }

      this.spr_u203C_.spr_u2516__u2440_/* $VF was: spr┖⑀ */(securerandom);
      return this;
   }

   public sprbkk spr_u2554__u2440_/* $VF was: spr╔⑀ */(String s) throws NoSuchProviderException {
      if (this.spr_u2026_ != null) {
         throw new IllegalStateException(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("A}qywf2Tsqf}`k2Q`wsf}`2esa2vwt{|wv2{|2fzw2q}|af`gqf}`<"));
      }

      this.spr_u203C_.spr_u2554__u2440_/* $VF was: spr╔⑀ */(s);
      return this;
   }

   public com.spire.presentation.packages.sprbkk spr_u3020__u2440_(com.spire.presentation.packages.sprox arg0) {
      ((com.spire.presentation.packages.sprypk)(this)).spr_u203C_ = arg0;
      return (com.spire.presentation.packages.sprbkk)(this);
   }

   public sprbkk spr_u2583__u2444_/* $VF was: spr▃⑄ */(String s) {
      this.spr_u201D_.add(s);
      return this;
   }

   public sprbkk(String s, int i, X509TrustManager[] ax509trustmanager) {
      this(s + ":" + i, ax509trustmanager);
   }

   @Override
   public com.spire.presentation.packages.sprpmk spr_u2535__u2013_() {
      com.spire.presentation.packages.spres recoveredValue0 = ((com.spire.presentation.packages.sprbkk)(this)).spr_u2018_;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprsy recoveredValue1 = ((com.spire.presentation.packages.sprbkk)(this)).spr_u2026_;
         if (recoveredValue1 != null) {
            com.spire.presentation.packages.sprox recoveredValue2 = ((com.spire.presentation.packages.sprypk)(this)).spr_u203C_;
            if (recoveredValue2 != null) {
               com.spire.presentation.packages.sprpmk recoveredValue3 = super.spr_u2535__u2013_();
               return (com.spire.presentation.packages.sprpmk)(recoveredValue3);
            } else {
               com.spire.presentation.packages.sprhhk recoveredValue12 = new com.spire.presentation.packages.sprhhk((com.spire.presentation.packages.spryz)((((com.spire.presentation.packages.sprbkk)(this)).spr_u201C_)), (com.spire.presentation.packages.sprsy)((((com.spire.presentation.packages.sprbkk)(this)).spr_u2026_)), (int)((((com.spire.presentation.packages.sprbkk)(this)).spr_u00B6_)), (com.spire.presentation.packages.spres)((((com.spire.presentation.packages.sprbkk)(this)).spr_u2018_)), (java.util.Set)((((com.spire.presentation.packages.sprbkk)(this)).spr_u201D_)), (java.lang.Long)((((com.spire.presentation.packages.sprbkk)(this)).spr_u2020_)), (boolean)((((com.spire.presentation.packages.sprbkk)(this)).spr_u2031_)));
               ((com.spire.presentation.packages.sprypk)(this)).spr_u203C_ = recoveredValue12;
               com.spire.presentation.packages.sprpmk recoveredValue13 = super.spr_u2535__u2013_();
               return (com.spire.presentation.packages.sprpmk)(recoveredValue13);
            }
         } else {
            com.spire.presentation.packages.spryjk recoveredValue14 = ((com.spire.presentation.packages.sprbkk)(this)).spr_u203C_;
            com.spire.presentation.packages.sprsy recoveredValue15 = ((com.spire.presentation.packages.spryjk)(recoveredValue14)).spr_u2535__u2013_();
            ((com.spire.presentation.packages.sprbkk)(this)).spr_u2026_ = recoveredValue15;
            com.spire.presentation.packages.sprox recoveredValue16 = ((com.spire.presentation.packages.sprypk)(this)).spr_u203C_;
            if (recoveredValue16 != null) {
               com.spire.presentation.packages.sprpmk recoveredValue17 = super.spr_u2535__u2013_();
               return (com.spire.presentation.packages.sprpmk)(recoveredValue17);
            } else {
               com.spire.presentation.packages.sprhhk recoveredValue26 = new com.spire.presentation.packages.sprhhk((com.spire.presentation.packages.spryz)((((com.spire.presentation.packages.sprbkk)(this)).spr_u201C_)), (com.spire.presentation.packages.sprsy)((((com.spire.presentation.packages.sprbkk)(this)).spr_u2026_)), (int)((((com.spire.presentation.packages.sprbkk)(this)).spr_u00B6_)), (com.spire.presentation.packages.spres)((((com.spire.presentation.packages.sprbkk)(this)).spr_u2018_)), (java.util.Set)((((com.spire.presentation.packages.sprbkk)(this)).spr_u201D_)), (java.lang.Long)((((com.spire.presentation.packages.sprbkk)(this)).spr_u2020_)), (boolean)((((com.spire.presentation.packages.sprbkk)(this)).spr_u2031_)));
               ((com.spire.presentation.packages.sprypk)(this)).spr_u203C_ = recoveredValue26;
               com.spire.presentation.packages.sprpmk recoveredValue27 = super.spr_u2535__u2013_();
               return (com.spire.presentation.packages.sprpmk)(recoveredValue27);
            }
         }
      } else {
         com.spire.presentation.packages.sprgmk recoveredValue29 = new com.spire.presentation.packages.sprgmk((com.spire.presentation.packages.sprbkk)(this));
         ((com.spire.presentation.packages.sprbkk)(this)).spr_u2018_ = recoveredValue29;
         com.spire.presentation.packages.sprsy recoveredValue30 = ((com.spire.presentation.packages.sprbkk)(this)).spr_u2026_;
         if (recoveredValue30 != null) {
            com.spire.presentation.packages.sprox recoveredValue31 = ((com.spire.presentation.packages.sprypk)(this)).spr_u203C_;
            if (recoveredValue31 != null) {
               com.spire.presentation.packages.sprpmk recoveredValue32 = super.spr_u2535__u2013_();
               return (com.spire.presentation.packages.sprpmk)(recoveredValue32);
            } else {
               com.spire.presentation.packages.sprhhk recoveredValue41 = new com.spire.presentation.packages.sprhhk((com.spire.presentation.packages.spryz)((((com.spire.presentation.packages.sprbkk)(this)).spr_u201C_)), (com.spire.presentation.packages.sprsy)((((com.spire.presentation.packages.sprbkk)(this)).spr_u2026_)), (int)((((com.spire.presentation.packages.sprbkk)(this)).spr_u00B6_)), (com.spire.presentation.packages.spres)((((com.spire.presentation.packages.sprbkk)(this)).spr_u2018_)), (java.util.Set)((((com.spire.presentation.packages.sprbkk)(this)).spr_u201D_)), (java.lang.Long)((((com.spire.presentation.packages.sprbkk)(this)).spr_u2020_)), (boolean)((((com.spire.presentation.packages.sprbkk)(this)).spr_u2031_)));
               ((com.spire.presentation.packages.sprypk)(this)).spr_u203C_ = recoveredValue41;
               com.spire.presentation.packages.sprpmk recoveredValue42 = super.spr_u2535__u2013_();
               return (com.spire.presentation.packages.sprpmk)(recoveredValue42);
            }
         } else {
            com.spire.presentation.packages.spryjk recoveredValue43 = ((com.spire.presentation.packages.sprbkk)(this)).spr_u203C_;
            com.spire.presentation.packages.sprsy recoveredValue44 = ((com.spire.presentation.packages.spryjk)(recoveredValue43)).spr_u2535__u2013_();
            ((com.spire.presentation.packages.sprbkk)(this)).spr_u2026_ = recoveredValue44;
            com.spire.presentation.packages.sprox recoveredValue45 = ((com.spire.presentation.packages.sprypk)(this)).spr_u203C_;
            if (recoveredValue45 != null) {
               com.spire.presentation.packages.sprpmk recoveredValue46 = super.spr_u2535__u2013_();
               return (com.spire.presentation.packages.sprpmk)(recoveredValue46);
            } else {
               com.spire.presentation.packages.sprhhk recoveredValue55 = new com.spire.presentation.packages.sprhhk((com.spire.presentation.packages.spryz)((((com.spire.presentation.packages.sprbkk)(this)).spr_u201C_)), (com.spire.presentation.packages.sprsy)((((com.spire.presentation.packages.sprbkk)(this)).spr_u2026_)), (int)((((com.spire.presentation.packages.sprbkk)(this)).spr_u00B6_)), (com.spire.presentation.packages.spres)((((com.spire.presentation.packages.sprbkk)(this)).spr_u2018_)), (java.util.Set)((((com.spire.presentation.packages.sprbkk)(this)).spr_u201D_)), (java.lang.Long)((((com.spire.presentation.packages.sprbkk)(this)).spr_u2020_)), (boolean)((((com.spire.presentation.packages.sprbkk)(this)).spr_u2031_)));
               ((com.spire.presentation.packages.sprypk)(this)).spr_u203C_ = recoveredValue55;
               com.spire.presentation.packages.sprpmk recoveredValue56 = super.spr_u2535__u2013_();
               return (com.spire.presentation.packages.sprpmk)(recoveredValue56);
            }
         }
      }
   }

   public sprbkk spr_u00A7__u2446_/* $VF was: spr§⑆ */(spryz spryz) {
      this.spr_u201C_ = spryz;
      return this;
   }

   public sprbkk spr_u222F__u2444_/* $VF was: spr∯⑄ */(KeyManager keymanager) {
      if (this.spr_u2026_ != null) {
         throw new IllegalStateException(sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r;=?; ~\u0012?7*;,-~\u0017,1? 1&~#?'~0;27:;0~=0t*<;t=;0'*&+7*;,z"));
      }

      this.spr_u203C_.spr_u222F__u2444_/* $VF was: spr∯⑄ */(keymanager);
      return this;
   }
}
