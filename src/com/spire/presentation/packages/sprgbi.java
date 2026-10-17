package com.spire.presentation.packages;

import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.PBEKeySpec;
import javax.security.auth.Destroyable;

public class sprgbi implements PBEKey, Destroyable {
   public int spr_u2022_;
   private final int spr_u00AE_;
   public int spr_u00A9_;
   public int spr_u2019_;
   public int spr_u00B6_;
   public String spr_u201C_;
   public sprlem spr_u2018_;
   private final sprbj spr_u2020_;
   public boolean spr_u2026_;
   private final char[] spr_u203C_;
   private final byte[] spr_u201D_;
   private final AtomicBoolean spr_u2031_ ;

   public int spr_u2583_/* $VF was: spr▃ */() {
      int i = this.spr_u2022_;
      spr_u2154__u233E_/* $VF was: spr⅔⌾ */(this);
      return i;
   }

   @Override
   public String getAlgorithm() {
      String s = this.spr_u201C_;
      spr_u2154__u233E_/* $VF was: spr⅔⌾ */(this);
      return s;
   }

   @Override
   public byte[] getSalt() {
      byte[] abyte = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
      spr_u2154__u233E_/* $VF was: spr⅔⌾ */(this);
      return abyte;
   }

   @Override
   public byte[] getEncoded() {
      byte[] abyte;
      sprgbi sprgbi;
      if (this.spr_u2020_ != null) {
         sprtpk sprtpk;
         abyte = (this.spr_u2020_ instanceof sprkpk ? (sprtpk)((sprkpk)this.spr_u2020_).spr_u25D1_/* $VF was: spr◑ */() : (sprtpk = (sprtpk)this.spr_u2020_)).spr_u2447_/* $VF was: spr⑇ */();
         sprgbi = this;
      } else if (this.spr_u2022_ == 2) {
         sprgbi = this;
         abyte = sprkuh.spr_u2042__u2030_/* $VF was: spr⁂‰ */(this.spr_u203C_);
      } else if (this.spr_u2022_ == 5) {
         sprgbi = this;
         abyte = sprkuh.spr_uFEFF__u2014__u2031_/* $VF was: spr﻿—‱ */(this.spr_u203C_);
      } else {
         sprgbi = this;
         abyte = sprkuh.spr_u2444__u2031_/* $VF was: spr⑄‱ */(this.spr_u203C_);
      }

      spr_u2154__u233E_/* $VF was: spr⅔⌾ */(sprgbi);
      return abyte;
   }

   @Override
   public String getFormat() {
      spr_u2154__u233E_/* $VF was: spr⅔⌾ */(this);
      return sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("#c&");
   }

   public int spr_u2525_/* $VF was: spr┥ */() {
      int i = this.spr_u00A9_;
      spr_u2154__u233E_/* $VF was: spr⅔⌾ */(this);
      return i;
   }

   

   public static void spr_u2154__u233E_/* $VF was: spr⅔⌾ */(Destroyable destroyable) {
      if (destroyable.isDestroyed()) {
         throw new IllegalStateException(sprcgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("4.&k7*,k=.:%\u007f/:8+902:/"));
      }
   }

   public int spr_u251B__u2022_/* $VF was: spr┛• */() {
      int i = this.spr_u00B6_;
      spr_u2154__u233E_/* $VF was: spr⅔⌾ */(this);
      return i;
   }

   

   @Override
   public void destroy() {
      if (!this.spr_u2031_.getAndSet(true)) {
         if (this.spr_u203C_ != null) {
            sproze.spr_u25A4__u201D_/* $VF was: spr▤” */(this.spr_u203C_, '\u0000');
         }

         if (this.spr_u201D_ != null) {
            sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u201D_, (byte)0);
         }
      }
   }

   public sprlem spr_u203C__u201C_/* $VF was: spr‼“ */() {
      sprlem sprlem = this.spr_u2018_;
      spr_u2154__u233E_/* $VF was: spr⅔⌾ */(this);
      return sprlem;
   }

   @Override
   public int getIterationCount() {
      int i = this.spr_u00AE_;
      spr_u2154__u233E_/* $VF was: spr⅔⌾ */(this);
      return i;
   }

   @Override
   public char[] getPassword() {
      char[] achar = sproze.spr_u2580__u2046_/* $VF was: spr▀⁆ */(this.spr_u203C_);
      spr_u2154__u233E_/* $VF was: spr⅔⌾ */(this);
      if (achar == null) {
         throw new IllegalStateException(sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fMQR\u0010Q\u0002U\u001eP\u0015\u0002\u0010T\u0010K\u001dC\u0013N\u0014"));
      } else {
         return achar;
      }
   }

   public boolean spr_u2440__u2022_/* $VF was: spr⑀• */() {
      return this.spr_u2026_;
   }

   @Override
   public boolean isDestroyed() {
      return this.spr_u2031_.get();
   }

   public void spr_u250C__u203B_/* $VF was: spr┌※ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public sprbj spr_u2544__u2022_/* $VF was: spr╄• */() {
      sprbj sprbj = this.spr_u2020_;
      spr_u2154__u233E_/* $VF was: spr⅔⌾ */(this);
      return sprbj;
   }

   public int spr_u215C__u2031_/* $VF was: spr⅜‱ */() {
      int i = this.spr_u2019_;
      spr_u2154__u233E_/* $VF was: spr⅔⌾ */(this);
      return i;
   }


   public sprgbi(java.lang.String arg0, com.spire.presentation.packages.sprbj arg1) {
      super();
      java.util.concurrent.atomic.AtomicBoolean recoveredValue1 = new java.util.concurrent.atomic.AtomicBoolean((boolean)(((0 & 1) != 0)));
      this.spr_u2031_ = recoveredValue1;
      this.spr_u2026_ = ((0 & 1) != 0);
      this.spr_u201C_ = arg0;
      this.spr_u2020_ = arg1;
      this.spr_u203C_ = null;
      this.spr_u00AE_ = -1;
      this.spr_u201D_ = null;
      return;
   }

   public sprgbi(java.lang.String arg0, com.spire.presentation.packages.sprlem arg1, int arg2, int arg3, int arg4, int arg5, javax.crypto.spec.PBEKeySpec arg6, com.spire.presentation.packages.sprbj arg7) {
      super();
      java.util.concurrent.atomic.AtomicBoolean recoveredValue1 = new java.util.concurrent.atomic.AtomicBoolean((boolean)(((0 & 1) != 0)));
      this.spr_u2031_ = recoveredValue1;
      this.spr_u2026_ = ((0 & 1) != 0);
      this.spr_u201C_ = arg0;
      this.spr_u2018_ = arg1;
      this.spr_u2022_ = arg2;
      this.spr_u00A9_ = arg3;
      this.spr_u00B6_ = arg4;
      this.spr_u2019_ = arg5;
      char[] recoveredValue2 = ((javax.crypto.spec.PBEKeySpec)(arg6)).getPassword();
      this.spr_u203C_ = recoveredValue2;
      int recoveredValue3 = ((javax.crypto.spec.PBEKeySpec)(arg6)).getIterationCount();
      this.spr_u00AE_ = recoveredValue3;
      byte[] recoveredValue4 = ((javax.crypto.spec.PBEKeySpec)(arg6)).getSalt();
      this.spr_u201D_ = recoveredValue4;
      this.spr_u2020_ = arg7;
      return;
   }
}
