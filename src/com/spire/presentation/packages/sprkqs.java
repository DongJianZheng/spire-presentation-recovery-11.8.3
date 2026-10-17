package com.spire.presentation.packages;


import com.spire.presentation.packages.spragn;
import com.spire.presentation.packages.sprfiz;
import com.spire.presentation.packages.sprhdn;
import com.spire.presentation.packages.sprpdja;
import com.spire.presentation.packages.sprspga;
import com.spire.presentation.packages.sprtq;
import com.spire.presentation.packages.sprtyo;
import com.spire.presentation.packages.sprvts;
import com.spire.presentation.packages.sprvzm;
import com.spire.presentation.packages.sprzto;
import java.util.Iterator;

public class sprkqs extends sprvts {
   private static sprspga spr_u201D_ = new sprspga(sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0011\u001a\u0015TJA\u001f\u0007\u0015A"));
   private sprtyo spr_u2031_ = new sprtyo();

   public Object spr_u258B__u2556_/* $VF was: spr▋╖ */(sprspga sprspga, String s, Class oclass) throws Exception {
      if (sprspga != null && this.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprspga.spr_u25A5__u2022__uFEFF__u2014_/* $VF was: spr▥•﻿— */())) {
         try {
            return new sprpdja((byte[])this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprspga.spr_u25A5__u2022__uFEFF__u2014_/* $VF was: spr▥•﻿— */()), false);
         } catch (Exception exception) {
         }
      }

      return null;
   }

   public sprkqs(sprtyo sprtyo) {
      this.spr_u2031_ = new sprtyo(sprtyo);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprkqs(sprhdn sprhdn, boolean i) throws Exception {
      Iterator iterator = sprhdn.iterator();

      label113:
      while (true) {
         Iterator iterator1 = iterator;

         while (iterator1.hasNext()) {
            sprvzm a;
            if ((a = (sprvzm)iterator.next()).spr_u25CD__u2505_/* $VF was: spr◍┅ */()) {
               iterator1 = iterator;
            } else {
               byte[] abyte1 = new byte[(int)a.spr_u2546__u2504_/* $VF was: spr╆┄ */()];
               boolean flag2 = true;
               byte[] ax = abyte1;
               spreen spreen = a.spr_u2527__u2505_/* $VF was: spr┧┅ */();
               boolean flag = false /* VF: Semaphore variable */;

               label106: {
                  try {
                     flag = true;
                     int axx = 0;

                     while (axx < ax.length) {
                        int axxx;
                        if ((axxx = spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(ax, axx, ax.length - axx)) == 0) {
                           spreen = spreen;
                           flag = false;
                           break label106;
                        }

                        axx += axxx;
                     }

                     flag = false;
                  } finally {
                     if (flag) {
                        if (spreen != null) {
                           spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                        }
                     }
                  }

                  spreen = spreen;
               }

               boolean flag1;
               if (spreen != null) {
                  flag1 = (boolean)i;
                  spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               } else {
                  flag1 = (boolean)i;
               }

               sprvzm sprvzmx;
               if (flag1 && a.spr_u2509__u2021_/* $VF was: spr┉‡ */().startsWith("http")) {
                  StringBuilder stringbuilder = new StringBuilder().insert(0, sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("O%S!\u001d~\b"));
                  sprvzmx = a;
                  this.spr_u2585__u2557_/* $VF was: spr▅╗ */(stringbuilder.append(a.spr_u2509__u2021_/* $VF was: spr┉‡ */().substring(5)).toString(), ax);
               } else {
                  this.spr_u2585__u2557_/* $VF was: spr▅╗ */(
                     new StringBuilder()
                        .insert(0, sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0011\u001a\u0015TJA\u001f\u0007\u0015A"))
                        .append(a.spr_u2509__u2021_/* $VF was: spr┉‡ */())
                        .toString(),
                     ax
                  );
                  sprvzmx = a;
               }

               if (sprvzmx.spr_u2509__u2021_/* $VF was: spr┉‡ */().indexOf(47) < 0) {
                  continue label113;
               }

               iterator1 = iterator;
            }
         }

         return;
      }
   }

   private /* synthetic */ void spr_u2585__u2557_(String publicIdentifier, byte[] buffer) {
        this.spr_u2031_.spr_u2545__u00AC_((Object)publicIdentifier, (Object)buffer);
    }
}
