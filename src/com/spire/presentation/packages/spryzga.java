package com.spire.presentation.packages;

import java.util.Hashtable;

public class spryzga {
   private spruiha spr_u2026_;
   private Hashtable spr_u203C_ = new Hashtable();
   private char[] spr_u201D_;
   private sprwdha spr_u2031_ = new sprwdha(sprraia.spr_u201D_, sprraia.spr_u201D_, sprraia.spr_u201D_);

   public String spr_u2579__uFE3B__uFEFF__u2014_/* $VF was: spr╹︻﻿— */(String s, String s1) {
      if (s != null && s.length() != 0) {
         if (this.spr_u201D_ == null) {
            char[] achar1 = new char[20];
            boolean flag1 = true;
            this.spr_u201D_ = achar1;
         }

         if (this.spr_u201D_.length < s.length() + s1.length() + 1) {
            char[] achar = new char[Math.max(s.length() + s1.length() + 1, this.spr_u201D_.length << 1)];
            boolean flag = true;
            this.spr_u201D_ = achar;
         }

         sprraia.spr_u2013__u222B__uFEFF__u2014_/* $VF was: spr–∫﻿— */(s, 0, this.spr_u201D_, 0, s.length());
         this.spr_u201D_[s.length()] = ':';
         sprraia.spr_u2013__u222B__uFEFF__u2014_/* $VF was: spr–∫﻿— */(s1, 0, this.spr_u201D_, s.length() + 1, s1.length());
         return this.spr_u2026_.spr_u2517__u21A1__uFEFF__u2014_/* $VF was: spr┗↡﻿— */(this.spr_u201D_, 0, s.length() + s1.length() + 1);
      } else {
         return s1;
      }
   }

   public sprwdha spr_u2030__uFE3C__uFEFF__u2014_/* $VF was: spr‰︼﻿— */(String s, String s1, String s2, boolean i) {
      return this.spr_u2594__uFE3B__uFEFF__u2014_/* $VF was: spr▔︻﻿— */(s, s1, s2, (boolean)i);
   }

   public sprwdha spr_u2595__u2519_/* $VF was: spr▕┙ */(String s, String s1, String s2, boolean i) {
      if (!i) {
         s = this.spr_u2026_.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(s);
         s1 = this.spr_u2026_.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(s1);
         s2 = this.spr_u2026_.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(s2);
      }

      sprwdha sprwdha;
      if ((sprwdha = this.spr_u2594__uFE3B__uFEFF__u2014_/* $VF was: spr▔︻﻿— */(s, s1, s2, true)) == null) {
         sprwdha = new sprwdha(s, s1, s2);
         this.spr_u203C_.put(sprwdha, sprwdha);
      }

      return sprwdha;
   }

   public spryzga(spruiha spruiha) {
      this.spr_u2026_ = spruiha;
   }

   private sprwdha spr_u2594__uFE3B__uFEFF__u2014_(String arg0, String arg1, String arg2, boolean arg3) {
      if (arg3 || this.spr_u2026_.spr_u251A_(arg0) != null && this.spr_u2026_.spr_u251A_(arg1) != null && this.spr_u2026_.spr_u251A_(arg2) != null) {
         this.spr_u2031_.spr_u253D__uFE3B__uFEFF__u2014_(arg0, arg1, arg2);
         Object var5;
         return (var5 = this.spr_u203C_.get(this.spr_u2031_)) instanceof sprwdha ? (sprwdha)var5 : null;
      } else {
         return null;
      }
   }
}
