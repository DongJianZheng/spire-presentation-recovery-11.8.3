package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collection;

public class sprwve implements sprxi {
   private Collection spr_u2031_;

   public Collection spr_u2102__u2019_/* $VF was: sprℂ’ */() {
      return new ArrayList(this.spr_u2031_);
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer()).append(sprkzn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00148|4\u000fb a)n8d#c\u001fy#\u007f)]-\u007f-`)y)\u007f?7lVF"));
      stringbuffer.append(sprosda.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u001chSgPn_\u007fUdR1\u001c") + this.spr_u2031_ + "\n");
      stringbuffer.append("]");
      return stringbuffer.toString();
   }

   public sprwve(Collection collection) {
      if (collection == null) {
         throw new NullPointerException(sprkzn.spr_u2156__u201C_/* $VF was: spr⅖“ */("/b a)n8d#cln-c\"b8-.hlc9a "));
      }

      this.spr_u2031_ = collection;
   }

   @Override
   public Object clone() {
      return new sprwve(this.spr_u2031_);
   }
}
