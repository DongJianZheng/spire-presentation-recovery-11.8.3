package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Set;
import java.util.Vector;

public class sprgem {
   private static final Set spr_u203C_;
   private Vector spr_u201D_;
   private Hashtable spr_u2031_ = new Hashtable();

   public void spr_u2103__u2476_/* $VF was: spr℃⑶ */(sprlem sprlem, boolean i, sprco sprco) throws IOException {
      this.spr_u2031__u2500_/* $VF was: spr‱─ */(sprlem, (boolean)i, sprco.spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
   }

   public void spr_u21C6__u222C_/* $VF was: spr⇆∬ */(sprlem sprlem, boolean i, sprco sprco) throws IOException {
      this.spr_u215E__u222C_/* $VF was: spr⅞∬ */(sprlem, (boolean)i, sprco.spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
   }

   public sprgem() {
      this.spr_u201D_ = new Vector();
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u201D_.isEmpty();
   }

   public void spr_u2031__u2500_/* $VF was: spr‱─ */(sprlem sprlem, boolean i, byte[] abyte) {
      this.spr_u25A1__u2476_/* $VF was: spr□⑶ */(new sprrdm(sprlem, (boolean)i, abyte));
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_ = new Hashtable();
      this.spr_u201D_ = new Vector();
   }

   public void spr_u2046__u2500_/* $VF was: spr⁆─ */(sprlem sprlem) {
      if (!this.spr_u2031_.containsKey(sprlem)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3>\"#85?)8f"))
               .append(sprlem)
               .append(sprgjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("et*nej7\u007f6\u007f+n"))
               .toString()
         );
      }

      this.spr_u201D_.removeElement(sprlem);
      this.spr_u2031_.remove(sprlem);
   }

   static {
      HashSet hashset;
      (hashset = new HashSet()).add(sprrdm.spr_u00A7_);
      hashset.add(sprrdm.spr_u201D_);
      hashset.add(sprrdm.spr_uFE3C_);
      hashset.add(sprrdm.spr_u201C_);
      spr_u203C_ = Collections.unmodifiableSet(hashset);
   }

   public void spr_u25A1__u2476_/* $VF was: spr□⑶ */(sprrdm sprrdm) {
      if (!this.spr_u2031_.containsKey(sprrdm.spr_u2042__u21AE_/* $VF was: spr⁂↮ */())) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3>\"#85?)8f"))
               .append(sprrdm.spr_u2042__u21AE_/* $VF was: spr⁂↮ */())
               .append(sprgjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("et*nej7\u007f6\u007f+n"))
               .toString()
         );
      }

      this.spr_u2031_.put(sprrdm.spr_u2042__u21AE_/* $VF was: spr⁂↮ */(), sprrdm);
   }

   public sprhgm spr_u2023_/* $VF was: spr‣ */() {
      sprrdm[] asprrdm1 = new sprrdm[this.spr_u201D_.size()];
      boolean flag = true;
      sprrdm[] asprrdm = asprrdm1;

      int i;
      for (int j = i = 0; j != this.spr_u201D_.size(); j = i) {
         int k = i;
         sprrdm sprrdm = (sprrdm)this.spr_u2031_.get(this.spr_u201D_.elementAt(i));
         i++;
         asprrdm[k] = sprrdm;
      }

      return new sprhgm(asprrdm);
   }

   public void spr_u244A__u2500_/* $VF was: spr⑊─ */(sprrdm sprrdm) {
      if (this.spr_u2031_.containsKey(sprrdm.spr_u2042__u21AE_/* $VF was: spr⁂↮ */())) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3>\"#85?)8f"))
               .append(sprrdm.spr_u2042__u21AE_/* $VF was: spr⁂↮ */())
               .append(sprgjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("e{)h {!ce{!~ ~"))
               .toString()
         );
      }

      this.spr_u201D_.addElement(sprrdm.spr_u2042__u21AE_/* $VF was: spr⁂↮ */());
      this.spr_u2031_.put(sprrdm.spr_u2042__u21AE_/* $VF was: spr⁂↮ */(), sprrdm);
   }

   public boolean spr_u2042__u2500_/* $VF was: spr⁂─ */(sprlem sprlem) {
      return this.spr_u2031_.containsKey(sprlem);
   }

   public sprrdm spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem sprlem) {
      return (sprrdm)this.spr_u2031_.get(sprlem);
   }

   public void spr_u215E__u222C_/* $VF was: spr⅞∬ */(sprlem sprlem, boolean i, byte[] abyte) {
      if (!this.spr_u2031_.containsKey(sprlem)) {
         this.spr_u201D_.addElement(sprlem);
         this.spr_u2031_.put(sprlem, new sprrdm(sprlem, (boolean)i, new sprfvg(sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte))));
      } else {
         if (!spr_u203C_.contains(sprlem)) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprhlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3>\"#85?)8f"))
                  .append(sprlem)
                  .append(sprgjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("e{)h {!ce{!~ ~"))
                  .toString()
            );
         }

         sprszm sprszmx = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(
            sprfvg.spr_u2531__u201C_/* $VF was: spr┱“ */(((sprrdm)this.spr_u2031_.get(sprlem)).spr_u2512__u21AE_/* $VF was: spr┒↮ */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()
         );
         sprszm sprszmx__local136_17 = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
         sprrvm sprrvm = new sprrvm(sprszmx__local136_17.spr_u2339_/* $VF was: spr⌹ */() + sprszmx__local136_17.spr_u2339_/* $VF was: spr⌹ */());

         Enumeration enumeration;
         for (Enumeration enumeration2 = enumeration = sprszmx__local136_17.spr_u2532__u222B_/* $VF was: spr┲∫ */(); enumeration2.hasMoreElements(); enumeration2 = enumeration) {
            sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */((sprco)enumeration.nextElement());
         }

         for (Enumeration enumeration1 = enumeration = sprszmx__local136_17.spr_u2532__u222B_/* $VF was: spr┲∫ */(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
            sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */((sprco)enumeration.nextElement());
         }

         try {
            this.spr_u2031_.put(sprlem, new sprrdm(sprlem, (boolean)i, new sprcen(sprrvm).spr_u2018_/* $VF was: spr‘ */()));
         } catch (IOException ioexception) {
            throw new sprhbn(ioexception.getMessage(), ioexception);
         }
      }
   }

   public void spr_u21C7__u2501_/* $VF was: spr⇇━ */(sprhgm sprhgm) {
      sprlem[] asprlem = sprhgm.spr_u322E__u20DE__u201D_/* $VF was: spr㈮⃞” */();

      int i;
      for (int j = i = 0; j != asprlem.length; j = i) {
         sprlem sprlemx = asprlem[i];
         sprrdm sprrdm = sprhgm.spr_u2550__u222D_/* $VF was: spr═∭ */(sprlemx);
         sprlem sprlemx__local163_17 = sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprlemx);
         boolean flag = sprrdm.spr_u2013__u21C7_/* $VF was: spr–⇇ */();
         i++;
         this.spr_u215E__u222C_/* $VF was: spr⅞∬ */(sprlemx__local163_17, flag, sprrdm.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
      }
   }
}
