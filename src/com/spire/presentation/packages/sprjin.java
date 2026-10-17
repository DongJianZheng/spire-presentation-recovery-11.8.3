package com.spire.presentation.packages;

@sprtea
public abstract class sprjin {
   private int spr_u203C_ = 95;
   private sprqt spr_u201D_;
   private int spr_u2031_;

   @sprtea
   public byte[] spr_u253D__u2507_/* $VF was: spr┽┇ */(byte[] abyte, sprtqo sprtqo) {
      try {
         if (sprtqo != null && sprtqo.spr_u25A2__u251B_/* $VF was: spr▢┛ */()) {
            sprvyo sprvyo = sprtqo.spr_u244A__u251B_/* $VF was: spr⑊┛ */(abyte);

            try {
               abyte = this.spr_u2534__u2507_/* $VF was: spr┴┇ */(sprvyo);
            } finally {
               if (sprvyo != null) {
                  sprvyo.spr_u215D__u2122_/* $VF was: spr⅝™ */();
               }
            }
         }
      } catch (Exception exception) {
         sprqt sprqt = this.spr_u201D_;
         int i = this.spr_u2031_;
         String s = sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0006\n.\u0000*G,\u0006!\t \u0013o\u0005*G,\u0015 \u0017?\u0002+G-\u0002,\u0006:\u0014*]o\u001c\u007f\u001a"
         );
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = exception.getMessage();
         sprqt.spr_u251A__u2013_/* $VF was: spr┚– */(2, i, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }

      return abyte;
   }

   @sprtea
   public byte[] spr_u2534__u2507_/* $VF was: spr┴┇ */(sprvyo sprvyo) {
      sprpdja sprpdjax = new sprpdja();
      sprpdja sprpdjax__local41_15 = sprpdjax;
      if (this.spr_u246B__u2508_/* $VF was: spr⑫┈ */(sprvyo.spr_u2328__u2509_/* $VF was: spr⌨┉ */())) {
         sprvyo.spr_u2550__u251A_/* $VF was: spr═┚ */(sprpdjax__local41_15, sprvyo.spr_u2328__u2509_/* $VF was: spr⌨┉ */());
      } else if (sprvyo.spr_u2328__u2509_/* $VF was: spr⌨┉ */() == 9 && this.spr_u246B__u2508_/* $VF was: spr⑫┈ */(6)) {
         sprvyo.spr_u2550__u251A_/* $VF was: spr═┚ */(sprpdjax__local41_15, 6);
         this.spr_u201D_
            .spr_u251A__u2013_/* $VF was: spr┚– */(
               2,
               this.spr_u2031_,
               sprali.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "z${MT\u0000\\\nX\u001e\u001d\fO\b\u001d\u0003R\u0019\u001d\u001eH\u001dM\u0002O\u0019X\t\u0011MT\u0000\\\nXM^\u0002S\u001bX\u001fI\bYMI\u0002\u001d=s*"
               )
            );
      } else {
         sprvyo.spr_u322D__u20DF__u251B_/* $VF was: spr㈭⃟┛ */(sprpdjax__local41_15, this.spr_u203C_);
         String s = sprvyo.spr_u2328__u2509_/* $VF was: spr⌨┉ */() == 0
            ? sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("2!\f!\b8\t")
            : spraep.spr_u257A__u2521_/* $VF was: spr╺┡ */(sprvyo.spr_u2328__u2509_/* $VF was: spr⌨┉ */());
         this.spr_u201D_
            .spr_u257B__u2013_/* $VF was: spr╻– */(
               2,
               this.spr_u2031_,
               sprali.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0016\r\u0010\u001d\u0004P\fZ\bNM\\\u001fXMS\u0002IMN\u0018M\u001dR\u001fI\bYA\u001d\u0004P\fZ\b\u001d\u000eR\u0003K\bO\u0019X\t\u001d\u0019RMw=x*"
               ),
               s
            );
      }

      return sprmvo.spr_u25A2__u2516_/* $VF was: spr▢┖ */(sprpdjax__local41_15);
   }

   @sprtea
   public byte[] spr_u2586__u2508_/* $VF was: spr▆┈ */(byte[] abyte) {
      if (this.spr_u3181__u2507_/* $VF was: sprㆁ┇ */(abyte)) {
         return abyte;
      }

      try {
         sprvyo sprvyo = new sprvyo(abyte);

         try {
            return this.spr_u2534__u2507_/* $VF was: spr┴┇ */(sprvyo);
         } finally {
            if (sprvyo != null) {
               sprvyo.spr_u215D__u2122_/* $VF was: spr⅝™ */();
            }
         }
      } catch (Exception exception) {
         return this.spr_u2586__u2508_/* $VF was: spr▆┈ */(sprsto.spr_u2509__u251B_/* $VF was: spr┉┛ */());
      }
   }

   public sprjin(int i, sprqt sprqt, int j) {
      this.spr_u203C_ = i;
      this.spr_u201D_ = sprqt;
      this.spr_u2031_ = j;
   }

   @sprtea
   public boolean spr_u246B__u2508_/* $VF was: spr⑫┈ */(int i) {
      return false;
   }

   @sprtea
   public boolean spr_u3181__u2507_/* $VF was: sprㆁ┇ */(byte[] abyte) {
      return this.spr_u246B__u2508_/* $VF was: spr⑫┈ */(sprsto.spr_u253A__u251B_/* $VF was: spr┺┛ */(abyte));
   }
}
