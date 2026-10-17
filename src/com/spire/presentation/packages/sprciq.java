package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public final class sprciq {
   private final List<String> spr_u2031_ = new ArrayList<>(20);

   public static List<String> spr_u2584__u2534_/* $VF was: spr▄┴ */(sprciq properties) {
      return properties.spr_u2031_;
   }

   public sprciq spr_u257E__u2533_/* $VF was: spr╾┳ */(String s) {
      int i;
      if ((i = s.indexOf(":", 1)) != -1) {
         return this.spr_u252A__u2533_/* $VF was: spr┪┳ */(s.substring(0, i), s.substring(i + 1));
      } else {
         return s.startsWith(":") ? this.spr_u252A__u2533_/* $VF was: spr┪┳ */("", s.substring(1)) : this.spr_u252A__u2533_/* $VF was: spr┪┳ */("", s);
      }
   }

   public sprciq spr_u2533__u2444_/* $VF was: spr┳⑄ */(String s, String s1) {
      this.spr_u232B__u2533_/* $VF was: spr⌫┳ */(s, s1);
      return this.spr_u252A__u2533_/* $VF was: spr┪┳ */(s, s1);
   }

   public sprciq spr_u2553__u2534_/* $VF was: spr╓┴ */(String s) {
      byte b0;
      for (byte b1 = b0 = 0; b1 < this.spr_u2031_.size(); b1 = b0) {
         if (s.equalsIgnoreCase(this.spr_u2031_.get(b0))) {
            this.spr_u2031_.remove(b0);
            byte b2 = b0;
            b0 -= 2;
            this.spr_u2031_.remove(b2);
         }

         b0 += 2;
      }

      return this;
   }

   public sprciq spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(String s) {
      int i;
      if ((i = s.indexOf(":")) == -1) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("<>\f(\u00195\n$\f4I8\f1\r5\u001bjI")).append(s).toString()
         );
      } else {
         return this.spr_u2533__u2444_/* $VF was: spr┳⑄ */(s.substring(0, i).trim(), s.substring(i + 1));
      }
   }

   public sprciq spr_u252A__u2533_/* $VF was: spr┪┳ */(String s, String s1) {
      this.spr_u2031_.add(s);
      this.spr_u2031_.add(s1.trim());
      return this;
   }

   public sprciq spr_u2530__u2444_/* $VF was: spr┰⑄ */(String s, String s1) {
      this.spr_u232B__u2533_/* $VF was: spr⌫┳ */(s, s1);
      this.spr_u2553__u2534_/* $VF was: spr╓┴ */(s);
      this.spr_u252A__u2533_/* $VF was: spr┪┳ */(s, s1);
      return this;
   }

   public String spr_u251A_/* $VF was: spr┚ */(String s) {
      int i;
      for (int j = i = this.spr_u2031_.size() - 2; j >= 0; j = i) {
         if (s.equalsIgnoreCase(this.spr_u2031_.get(i))) {
            return this.spr_u2031_.get(i + 1);
         }

         i -= 2;
      }

      return null;
   }

   public sprycq spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprycq(this, null);
   }

   private void spr_u232B__u2533_(String arg0, String arg1) {
      if (arg0 == null) {
         throw new IllegalArgumentException(sprato.spr_u2156__u201C_("t!w%:}'`t5v,"));
      } else if (arg0.isEmpty()) {
         throw new IllegalArgumentException(sprhyda.spr_u2156__u201C_("\u00071\u00045I9\u001ap\f=\u0019$\u0010"));
      } else {
         int var3 = 0;
         int var4 = arg0.length();

         for(int var10000 = var3; var10000 < var4; var10000 = var3) {
            char var5;
            if ((var5 = arg0.charAt(var3)) <= 31 || var5 >= 127) {
               String var10002 = sprato.spr_u2156__u201C_("O.\u007f8j%y4\u007f$:#r!h`?c*tb`{4:e~`s.:(\u007f!~%h`t!w% `?3");
               Object[] var10003 = new Object[3];
               boolean var10005 = true;
               var10003[0] = Integer.valueOf(var5);
               var10003[1] = var3;
               var10003[2] = arg0;
               throw new IllegalArgumentException(String.format(var10002, var10003));
            }

            ++var3;
         }

         if (arg1 == null) {
            throw new IllegalArgumentException(sprhyda.spr_u2156__u201C_("\u001f1\u0005%\fpTmI>\u001c<\u0005"));
         } else {
            var3 = 0;
            var4 = arg1.length();

            for(int var9 = var3; var9 < var4; var9 = var3) {
               char var8;
               if ((var8 = arg1.charAt(var3)) <= 31 || var8 >= 127) {
                  String var10 = sprato.spr_u2156__u201C_("\u0015t%b0\u007f#n%~`y({2:e9p.8:!n`?$:)t`r%{$\u007f2:6{,o% `?3");
                  Object[] var11 = new Object[3];
                  boolean var12 = true;
                  var11[0] = Integer.valueOf(var8);
                  var11[1] = var3;
                  var11[2] = arg1;
                  throw new IllegalArgumentException(String.format(var10, var11));
               }

               ++var3;
            }

         }
      }
   }
}
