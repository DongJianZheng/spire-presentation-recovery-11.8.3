package com.spire.presentation.packages;


import com.spire.presentation.packages.sprasr;
import com.spire.presentation.packages.spratr;
import com.spire.presentation.packages.sprcat;
import com.spire.presentation.packages.sprccr;
import com.spire.presentation.packages.sprdyr;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprkur;
import com.spire.presentation.packages.sprlqy;
import com.spire.presentation.packages.sprmbr;
import com.spire.presentation.packages.sprmtt;
import com.spire.presentation.packages.sprmwq;
import com.spire.presentation.packages.sprmzr;
import com.spire.presentation.packages.sprqtx;
import com.spire.presentation.packages.sprryq;
import com.spire.presentation.packages.sprset;
import com.spire.presentation.packages.sprtwr;
import com.spire.presentation.packages.sprvet;
import com.spire.presentation.packages.sprwiy;
import com.spire.presentation.packages.sprwlt;
import com.spire.presentation.packages.sprybt;
import com.spire.presentation.packages.sprzjy;
import java.util.Iterator;
public class sprdtr {
   public static void spr_u250A__u2543_/* $VF was: spr┊╃ */(sprybt sprybt, sprwiy sprwiy, sprzjy sprzjy, sprqtx sprqtx) throws Exception {
      if (sprwiy != null && sprzjy != null) {
         sprasr.spr_u2586__u2543_/* $VF was: spr▆╃ */(
            sprybt.spr_u2541__u2555_/* $VF was: spr╁╕ */(),
            sprybt.spr_u2541__u2555_/* $VF was: spr╁╕ */().spr_u2527__u2553_/* $VF was: spr┧╓ */(),
            sprybt.spr_u2541__u2555_/* $VF was: spr╁╕ */().spr_u257E__u2554_/* $VF was: spr╾╔ */(),
            sprwiy,
            sprqtx
         );
         spr_u250F__u2544_/* $VF was: spr┏╄ */(sprybt, sprzjy, sprqtx);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 << 3 ^ 4;
      int k1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int l1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static void spr_u2503__u2543_/* $VF was: spr┃╃ */(sprybt sprybt, sprlqy sprlqy, sprzjy sprzjy, sprqtx sprqtx) throws Exception {
      if (sprlqy != null && sprzjy != null) {
         spratr.spr_u257C__u2543_/* $VF was: spr╼╃ */(
            sprybt.spr_u2541__u2555_/* $VF was: spr╁╕ */(),
            sprybt.spr_u2541__u2555_/* $VF was: spr╁╕ */().spr_u2527__u2553_/* $VF was: spr┧╓ */(),
            sprybt.spr_u2541__u2555_/* $VF was: spr╁╕ */().spr_u257E__u2554_/* $VF was: spr╾╔ */(),
            sprlqy,
            sprqtx
         );
         spr_u250F__u2544_/* $VF was: spr┏╄ */(sprybt, sprzjy, sprqtx);
      }
   }

   private static /* synthetic */ void spr_u250F__u2544_(sprybt timeNodeBehaviorElementData, sprzjy timeBehaviorContainer, sprqtx deserializationContext) throws Exception {
        if (timeBehaviorContainer == null) {
            return;
        }
        sprkur.spr_u2109__u2543_((sprvet)timeNodeBehaviorElementData.spr_u2579__u2554_(), (sprcat)timeBehaviorContainer.spr_u251F__u2584_().spr_u2327__u2556_(), (sprqtx)deserializationContext);
        if (timeBehaviorContainer.spr_uFE3C__u2585_() != null && timeBehaviorContainer.spr_uFE3C__u2585_().spr_u2031__u2013_() > 0) {
            sprmtt a = timeNodeBehaviorElementData.spr_u232D__u2553_().spr_u322F__u20E0__u00AE_();
            Iterator a2 = timeBehaviorContainer.spr_uFE3C__u2585_().spr_u251F__u2556_().iterator();
            while (a2.hasNext()) {
                sprdyr a3 = (sprdyr)spresca.spr_u2527__u2158_((Object)((sprtwr)a2.next()), sprdyr.class);
                if (a3 == null) continue;
                a.spr_u250C__u2553_(a3.spr_u2540_());
            }
        }
        sprybt sprybt2 = timeNodeBehaviorElementData;
        sprybt2.spr_u253F__u2553_(sprdtr.spr_u2534__u2543_(timeBehaviorContainer.spr_u25A7__u2584_().spr_uFEFF__u2014__u2556_()));
        sprybt2.spr_u3180__u2554_(sprmwq.spr_u2020_);
        sprybt2.spr_u201D__u2553_(sprmbr.spr_u2018_);
        sprybt2.spr_u2102__u2541_(sprccr.spr_u2018_);
    }


    private static  sprryq spr_u2534__u2543_(long behAdditive) {
        switch ((int)behAdditive) {
            case 0: {
                return sprryq.spr_u2019_;
            }
            case 1: {
                return sprryq.spr_u201C_;
            }
        }
        return sprryq.spr_u00B6_;
    }
}
