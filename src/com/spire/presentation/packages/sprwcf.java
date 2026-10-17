package com.spire.presentation.packages;

public class sprwcf {
   public static sprgf spr_u257B__u2022_/* $VF was: spr╻• */(String s) {
      if (s.equals("SHA-1")) {
         return new sprwil();
      } else if (s.equals("SHA-224")) {
         return new sprthl();
      } else if (s.equals("SHA-256")) {
         return new sprohl();
      } else if (s.equals("SHA-384")) {
         return new sprmdl();
      } else if (s.equals("SHA-512")) {
         return new sprocl();
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprqyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("pRwYfSbRlO`X%Xl[`Oq\u001cdPbSwUqTh\u0006%")).append(s).toString()
         );
      }
   }
}
