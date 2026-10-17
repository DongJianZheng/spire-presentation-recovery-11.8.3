package com.spire.presentation.packages;

import com.spire.presentation.pdf.security.PdfSecurity;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprxif extends KeyPairGenerator {
   public sprpzf spr_u2018_;
   public SecureRandom spr_u2020_;
   public boolean spr_u2026_;
   private static Map spr_u203C_ = new HashMap();
   public spreyf spr_u201D_ = new spreyf();
   private final sprivf spr_u2031_;

   static {
      spr_u203C_.put(sprncf.spr_u2020_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprivf.spr_u201C_);
      spr_u203C_.put(sprncf.spr_u2026_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprivf.spr_u00AE_);
      spr_u203C_.put(sprncf.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprivf.spr_u00A9_);
      spr_u203C_.put(sprncf.spr_u2018_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprivf.spr_uFE3B_);
      spr_u203C_.put(sprncf.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprivf.spr_u2018_);
      spr_u203C_.put(sprncf.spr_u201C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprivf.spr_u2020_);
   }

   public sprxif(sprivf sprivf) {
      super(sprivf.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
      this.spr_u2020_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u2026_ = false;
      this.spr_u2031_ = sprivf;
   }

   public sprxif() {
      super(spropca.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u001a8\u00153\u0014&"));
      this.spr_u2020_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u2026_ = false;
      this.spr_u2031_ = null;
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2026_) {
         sprxif sprxif;
         if (this.spr_u2031_ != null) {
            sprxif = this;
            this.spr_u2018_ = new sprpzf(this.spr_u2020_, this.spr_u2031_);
         } else {
            sprxif = this;
            this.spr_u2018_ = new sprpzf(this.spr_u2020_, sprivf.spr_u201C_);
         }

         sprxif.spr_u201D_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2018_);
         this.spr_u2026_ = true;
      }

      sprsil sprsil;
      sprkdg sprkdg = (sprkdg)(sprsil = this.spr_u201D_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprozf sprozf = (sprozf)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprpmf(sprkdg), new sprcpf(sprozf));
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(
         PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0012\u0004\u0002W&\u001b\u0000\u0018\u0015\u001e\u0013\u001f\n'\u0006\u0005\u0006\u001a\u0002\u0003\u0002\u00054\u0007\u0002\u0014"
         )
      );
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      String s;
      if ((s = spr_u2580__u222F_/* $VF was: spr▀∯ */(algorithmparameterspec)) != null && spr_u203C_.containsKey(s)) {
         sprivf sprivf = (sprivf)spr_u203C_.get(s);
         this.spr_u2018_ = new sprpzf(securerandom, sprivf);
         if (this.spr_u2031_ != null && !sprivf.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equals(this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, spropca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a>\b{\u0001:\u0018)Q<\u00145\u0014)\u0010/\u001e)Q7\u001e8\u001a>\u0015{\u00054Q"))
                  .append(sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()))
                  .toString()
            );
         }

         this.spr_u201D_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2018_);
         this.spr_u2026_ = true;
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(
                  0,
                  PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u001e\t\u0001\u0006\u001b\u000e\u0013G'\u0006\u0005\u0006\u001a\u0002\u0003\u0002\u00054\u0007\u0002\u0014]W"
                  )
               )
               .append(algorithmparameterspec)
               .toString()
         );
      }
   }


   private static /* synthetic */ String spr_u2580__u222F_(AlgorithmParameterSpec arg0) {
           if (arg0 instanceof sprncf) {
               return ((sprncf)arg0).spr_u232D__uFEFF__u2014_();
           }
           return sprkoe.spr_u2578__u201D_(sprqff.spr_u2502__u222F_(arg0));
       }
}
