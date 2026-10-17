package com.spire.presentation.packages;


import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprzzz;
@sprtea
public class sprlqo {
   private int spr_u2026_;
   private byte[] spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public void spr_u2447__u224C_/* $VF was: spr⑇≌ */(int i) {
      this.spr_u222D__u00AE_/* $VF was: spr∭® */();
      this.spr_u2030__u251A_/* $VF was: spr‰┚ */();
      this.spr_u201D_ = i;
   }

   public void spr_u222C__u2516_/* $VF was: spr∬┖ */() {
      if (this.spr_u2516__u251A_/* $VF was: spr┖┚ */()) {
         this.spr_u233E__u251A_/* $VF was: spr⌾┚ */();
         this.spr_u2447__u224C_/* $VF was: spr⑇≌ */(this.spr_u2522__u2516_/* $VF was: spr┢┖ */() + 1);
      } else {
         this.spr_u2026_ >>= 1;
      }
   }

   public void spr_u222E__u251A_/* $VF was: spr∮┚ */(String s) {
      int i;
      for (int j = i = 0; j < s.length(); j = ++i) {
         switch (s.charAt(i)) {
            case '0':

               this.spr_u222C__u2516_/* $VF was: spr∬┖ */();
               break;
            case '1':
               this.spr_u252D__u2516_/* $VF was: spr┭┖ */();
               this.spr_u222C__u2516_/* $VF was: spr∬┖ */();
               break;
            default:
               throw new IllegalArgumentException(
                  sprzzz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u000f\u000f-\u000f2\u000b+\u000b-N1\u000f2\u000beN=\u0007+=+\u001c6\u00008N<\u00011\u001a>\u00071\u001d\u007f\u001d&\u0003=\u00013\u001d\u007f\u0001+\u0006:\u001c\u007f\u001a7\u000f1NoN0\u001c\u007f_q"
                  )
               );
         }
      }
   }

   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      if (this.spr_u2026_ != 128 && this.spr_u201D_ < this.spr_u203C_.length) {
         this.spr_u233E__u251A_/* $VF was: spr⌾┚ */();
      }
   }

   public void spr_u252D__u2516_/* $VF was: spr┭┖ */() {
      this.spr_u2031_ = this.spr_u2031_ + ((byte)this.spr_u2026_ & 255);
   }

   public int spr_u2522__u2516_/* $VF was: spr┢┖ */() {
      return this.spr_u201D_;
   }

   public sprlqo(byte[] abyte) {
      this.spr_u203C_ = abyte;
      this.spr_u2030__u251A_/* $VF was: spr‰┚ */();
   }

   private /* synthetic */ void spr_u2030__u251A_() {
        sprlqo sprlqo2 = this;
        sprlqo2.spr_u2026_ = 128;
        sprlqo2.spr_u2031_ = 0;
    }

   private /* synthetic */ void spr_u233E__u251A_() {
        this.spr_u203C_[this.spr_u2522__u2516_()] = (byte)this.spr_u2031_;
    }

   private boolean spr_u2516__u251A_() {
      int recoveredValue0 = this.spr_u2026_;
      if (recoveredValue0 != 1) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }
}
