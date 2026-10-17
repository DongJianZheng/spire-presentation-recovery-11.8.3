package com.spire.presentation.packages;

public class spreaka implements sprtca, spryra {
   private int spr_u2026_;
   private sprqeka spr_u203C_;
   private sprxcka spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public boolean hasNext() {
      this.spr_u2102__u2444__uFEFF__u2014_/* $VF was: sprℂ⑄﻿— */();
      if (this.spr_u201D_ == null && !this.spr_u2031_) {
         return false;
      }

      this.spr_u201D_ = this.spr_u2031_ ? sprqeka.spr_u232C__u2446__uFEFF__u2014_/* $VF was: spr⌬⑆﻿— */(this.spr_u203C_) : this.spr_u201D_.spr_u203C_;
      this.spr_u2031_ = false;
      return this.spr_u201D_ != null;
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }

   @Override
   public sprnyja spr_u2476__u2019_/* $VF was: spr⑶’ */() {
      Object object = this.spr_u222D__u2444__uFEFF__u2014_/* $VF was: spr∭⑄﻿— */().spr_u201D_;
      return new sprnyja(object, this.spr_u201D_.spr_u2031_);
   }

   public spreaka(sprqeka sprqeka) {
      this.spr_u203C_ = sprqeka;
      this.spr_u2026_ = sprqeka.spr_u2031__u2446__uFEFF__u2014_/* $VF was: spr‱⑆﻿— */(sprqeka);
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2102__u2444__uFEFF__u2014_/* $VF was: sprℂ⑄﻿— */();
      this.spr_u2031_ = true;
      this.spr_u201D_ = null;
   }

   @Override
   public Object next() {
      return this.spr_u2476__u2019_/* $VF was: spr⑶’ */();
   }

   @Override
   public Object spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u222D__u2444__uFEFF__u2014_/* $VF was: spr∭⑄﻿— */().spr_u201D_;
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u222D__u2444__uFEFF__u2014_/* $VF was: spr∭⑄﻿— */().spr_u2031_;
   }

   private sprxcka spr_u222D__u2444__uFEFF__u2014_() {
      this.spr_u2102__u2444__uFEFF__u2014_();
      if (this.spr_u201D_ == null) {
         throw new spreica(sprnvn.spr_u2156__u201C_("Whgkwtsr}t2oa&biaofo}hwb2dw`}tw&fnw&qi~jwefo}h5u2`{tar2c~c\u007fc|r2i`&s`fc`&fnw&~gar2c~c\u007fc|r<"));
      } else {
         return this.spr_u201D_;
      }
   }

   private void spr_u2102__u2444__uFEFF__u2014_() {
      if (this.spr_u2026_ != sprqeka.spr_u2031__u2446__uFEFF__u2014_(this.spr_u203C_)) {
         throw new spreica(sprbwn.spr_u2156__u201C_("Yuh=At~iItnidrc|\u007fd*n-~bsyxci~=nulsjxi=l{yx\u007f=yudn-xch`x\u007f|yr\u007f=z|~=ds~ilsytlihy#"));
      }
   }
}
