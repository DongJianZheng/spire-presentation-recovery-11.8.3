package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprfqf extends KeyPairGenerator {
   public boolean spr_u2020_;
   private static Map spr_u2026_ = new HashMap();
   public SecureRandom spr_u203C_;
   public sprhzf spr_u201D_;
   public sprayf spr_u2031_ = new sprayf();

   public sprfqf() {
      super(sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016V?@?"));
      this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u2020_ = false;
   }

   static {
      spr_u2026_.put(sprttl.spr_u2156__u201C_/* $VF was: spr⅖“ */("aahwhxb~6*?+?a4"), sprgvf.spr_u203C_);
      spr_u2026_.put(sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\"K4K;A=\u0015i\u001ch\u001c#L1O5Vc"), sprgvf.spr_u2046_);
      spr_u2026_.put(sprttl.spr_u2156__u201C_/* $VF was: spr⅖“ */("aahwhxb~4\"5*1a4"), sprgvf.spr_u2122_);
      spr_u2026_.put(sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\"K4K;A=\u0017a\u0016i\u0012#L1O5Vc"), sprgvf.spr_u2021_);
      spr_u2026_.put(sprttl.spr_u2156__u201C_/* $VF was: spr⅖“ */("aahwhxb~3 7+?a4"), sprgvf.spr_u2018_);
      spr_u2026_.put(sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\"K4K;A=\u0010c\u0014h\u001c#L1O5Vc"), sprgvf.spr_u2019_);
      spr_u2026_.put(sprmhf.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprgvf.spr_u203C_);
      spr_u2026_.put(sprmhf.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprgvf.spr_u2046_);
      spr_u2026_.put(sprmhf.spr_u201C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprgvf.spr_u2122_);
      spr_u2026_.put(sprmhf.spr_u2020_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprgvf.spr_u2021_);
      spr_u2026_.put(sprmhf.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprgvf.spr_u2018_);
      spr_u2026_.put(sprmhf.spr_u2018_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprgvf.spr_u2019_);
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      String s;
      if ((s = spr_u2580__u222F_/* $VF was: spr▀∯ */(algorithmparameterspec)) != null) {
         this.spr_u201D_ = new sprhzf(securerandom, (sprgvf)spr_u2026_.get(s));
         this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(this.spr_u201D_);
         this.spr_u2020_ = true;
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder().insert(0, sprttl.spr_u2156__u201C_/* $VF was: spr⅖“ */("n}qrkzc3Wrurjvsvu@wvd)'")).append(algorithmparameterspec).toString()
         );
      }
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2020_) {
         this.spr_u201D_ = new sprhzf(this.spr_u203C_, sprgvf.spr_u2019_);
         this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(this.spr_u201D_);
         this.spr_u2020_ = true;
      }

      sprsil sprsil;
      sprmzf sprmzf = (sprmzf)(sprsil = this.spr_u2031_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprtdg sprtdg = (sprtdg)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprbmf(sprmzf), new sprvlf(sprtdg));
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q#Ape<C?V9P8I\u0000E\"E=A$A\"w A3"));
   }


    private static  String spr_u2580__u222F_(AlgorithmParameterSpec arg0) {
        if (arg0 instanceof sprmhf) {
            return ((sprmhf)arg0).spr_u232D__uFEFF__u2014_();
        }
        return sprkoe.spr_u2578__u201D_(sprqff.spr_u2502__u222F_(arg0));
    }
}
