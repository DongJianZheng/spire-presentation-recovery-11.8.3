package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public class sprroe {
   private String spr_u2018_;
   public static final String spr_u2020_ = "1.3.6.1.4.1.8005.100.100.4";
   private List spr_u2026_ = new ArrayList();
   private List spr_u203C_ = new ArrayList();
   private sprypl spr_u201D_;
   private String spr_u2031_;

   public List spr_u2553__u201D_/* $VF was: spr╓” */() {
      return this.spr_u2026_;
   }

   public List spr_u232C__u2021_/* $VF was: spr⌬‡ */() {
      return this.spr_u203C_;
   }

   public sprypl spr_u2444__u201D_/* $VF was: spr⑄” */() {
      return this.spr_u201D_;
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, spreqea.spr_u2156__u201C_/* $VF was: spr⅖“ */("{d\r\u000b\r\u000b\r\u000b\u0017"))
         .append(this.spr_u2018_)
         .append("\n")
         .append(sprbtm.spr_u2156__u201C_/* $VF was: spr⅖“ */("-;\u0016 5;\u0017 _"))
         .append(this.spr_u2031_)
         .append("\n")
         .append(spreqea.spr_u2156__u201C_/* $VF was: spr⅖“ */("kzle^\u000b\r\u000b\u0017"))
         .append(this.spr_u203C_)
         .toString();
   }

   public String spr_u203C__u2021_/* $VF was: spr‼‡ */() {
      return this.spr_u2018_;
   }

   public sprroe(sprypl sprypl) {
      if (sprypl == null) {
         throw new IllegalArgumentException(
            sprbtm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "3\u001b(\u0007$ \u0011&\f6\u0010 \u0000nE\u0015\u0011 \u0017=\u0007!\u00111&1\u0017 \f2\f7\u0004 \u0000t\f'E\u001a0\u0018)"
            )
         );
      }

      this.spr_u201D_ = sprypl;
      sprujm[] asprujm;
      if ((asprujm = sprypl.spr_u215C__u2328_/* $VF was: spr⅜⌨ */(new sprlem("1.3.6.1.4.1.8005.100.100.4"))) != null) {
         try {
            for (int i = 0; i != asprujm.length; i++) {
               sprmdm sprmdm;
               String s;
               int j;
               if ((
                        j = (s = ((sprupm)(sprmdm = com.spire.presentation.packages.sprmdm.spr_u2531__u201C_/* $VF was: spr┱“ */(asprujm[i].spr_u2500__u21C7_/* $VF was: spr─⇇ */()[0]))
                                    .spr_u2153__u21AE_/* $VF was: spr⅓↮ */()
                                    .spr_u2542__u2019_/* $VF was: spr╂’ */()[0]
                                 .spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
                              .spr_u2327_/* $VF was: spr⌧ */())
                           .indexOf("://")
                     )
                     < 0
                  || j == s.length() - 1) {
                  throw new IllegalArgumentException(
                     new StringBuilder()
                        .insert(0, spreqea.spr_u2156__u201C_/* $VF was: spr⅖“ */("iLO\rNCHBODEJ\u000bBM\r}bf~\u000b]DABNRl^YCBYD_T\u000b\u0017\u000bv"))
                        .append(s)
                        .append("]")
                        .toString()
                  );
               }

               this.spr_u2018_ = s.substring(0, j);
               this.spr_u2031_ = s.substring(j + 3);
               if (sprmdm.spr_u2594__u21AE_/* $VF was: spr▔↮ */() != 1) {
                  throw new IllegalArgumentException(
                     new StringBuilder()
                        .insert(
                           0,
                           sprbtm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                              "\u0002*\u00196t\u0004 \u0011&\f6\u0010 \u0000t\u00135\t!\u0000'E5\u00171E:\n E1\u000b7\n0\u00000E5\u0016t\n7\u00111\u0011t\u0016 \u0017=\u000b3\u0016xE$\n8\f7\u001c\u0015\u0010 \r;\u0017=\u0011-EiE"
                           )
                        )
                        .append(s)
                        .toString()
                  );
               }

               sproug[] asproug = (sproug[])sprmdm.spr_u2551__u00AC_/* $VF was: spr║¬ */();

               int k;
               for (int l = k = 0; l != asproug.length; l = ++k) {
                  String s1 = new String(asproug[k].spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
                  spryoe spryoe = new spryoe(s1);
                  if (!this.spr_u2026_.contains(s1) && s1.startsWith(new StringBuilder().insert(0, "/").append(this.spr_u2018_).append("/").toString())) {
                     this.spr_u2026_.add(s1);
                     this.spr_u203C_.add(spryoe);
                  }
               }
            }
         } catch (IllegalArgumentException illegalargumentexception) {
            throw illegalargumentexception;
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, spreqea.spr_u2156__u201C_/* $VF was: spr⅖“ */("oJIGT\u000bHENDINI\u000b{d`x\rNU_HE^BBE\rBC\u000blh\rB^XXNI\u000bOR\r"))
                  .append(sprypl.spr_u2022_/* $VF was: spr• */())
                  .toString()
            );
         }
      }
   }

   public String spr_u2538__u201D_/* $VF was: spr┸” */() {
      return this.spr_u2031_;
   }
}
