package com.spire.presentation.packages;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Enumeration;
import java.util.LinkedHashSet;

@sprrsa
public class sprllia implements sprpta {
   private static sprllia spr_u2031_ = new sprllia();

   public String[] spr_u2531__u2242__uFEFF__u2014_/* $VF was: spr┱≂﻿— */() {
      LinkedHashSet linkedhashset = new LinkedHashSet();

      try {
         String s = sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */(".I \t>V$T(\t C9G)G9GbT(U\"S?E(Ub");
         Enumeration enumeration = Thread.currentThread().getContextClassLoader().getResources(s);

         label25:
         while (true) {
            Enumeration enumeration1 = enumeration;

            while (true) {
               if (!enumeration1.hasMoreElements()) {
                  break label25;
               }

               try {
                  URL url = (URL)enumeration.nextElement();
                  linkedhashset.add(url.getFile());
               } catch (Exception exception) {
                  sprvsca.spr_u2524__u00AE_/* $VF was: spr┤® */(exception.toString());
                  break;
               }

               enumeration1 = enumeration;
            }
         }
      } catch (Exception exception1) {
         sprvsca.spr_u2524__u00AE_/* $VF was: spr┤® */(exception1.toString());
      }

      String[] astring = new String[linkedhashset.size()];
      boolean flag = true;
      return (String[])linkedhashset.toArray(astring);
   }

   public sprvfia spr_u3181__u222E__uFEFF__u2014_/* $VF was: sprㆁ∮﻿— */(String s, boolean i, boolean j) {
      throw new UnsupportedOperationException();
   }

   public sprvfia[] spr_u215F__u253A_/* $VF was: spr⅟┺ */() {
      throw new UnsupportedOperationException();
   }

   public sprjcia spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      throw new UnsupportedOperationException();
   }

   public sprvfia[] spr_u253A__u2242__uFEFF__u2014_/* $VF was: spr┺≂﻿— */() {
      throw new UnsupportedOperationException();
   }

   @Override
   public Object[] spr_u2540__u2018_/* $VF was: spr╀‘ */(sprvfia sprvfia, boolean i) {
      if (sprvfia == null) {
         throw new IllegalArgumentException(sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("C)V/K?W)G\t[-G"));
      } else {
         sprclia sprclia;
         if ((sprclia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprvfia.spr_u2557__u201C_/* $VF was: spr╗“ */(), sprclia.class)) == null) {
            throw new IllegalArgumentException(
               sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "r4V(\u0006 S>RmD(\u0006,\u00069_=CmV?I;O)C)\u0006/_mR%CmT8H9O Cc\u0006\u001dG?G h,K(\u0006$UmG9R?O/S9C\u0019_=Cc"
               )
            );
         } else {
            return sprudia.spr_u2511__u25D0_/* $VF was: spr┑◐ */(this, sprclia);
         }
      }
   }

   public sprvfia spr_u233A__u222F__uFEFF__u2014_/* $VF was: spr⌺∯﻿— */(String s) {
      return this.spr_u3181__u222E__uFEFF__u2014_/* $VF was: sprㆁ∮﻿— */(s, false, false);
   }

   public sprvfia spr_u258E__u222E__uFEFF__u2014_/* $VF was: spr▎∮﻿— */(String s, boolean i) {
      return this.spr_u3181__u222E__uFEFF__u2014_/* $VF was: sprㆁ∮﻿— */(s, (boolean)i, false);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public spreen spr_u2578__u2242__uFEFF__u2014_/* $VF was: spr╸≂﻿— */(sprvfia sprvfia, String s) {
      InputStream inputstream = null;

      sprpdja sprpdja;
      label83: {
         try {
            try {
               sprpdja = com.spire.presentation.packages.sprpdja.spr_u253A__u2326__uFEFF__u2014_/* $VF was: spr┺⌦﻿— */(inputstream = sprvfia.spr_u21C7__u2503_/* $VF was: spr⇇┃ */().getResourceAsStream(s));
               break label83;
            } catch (IOException ioexception3) {
               sprvsca.spr_u2524__u00AE_/* $VF was: spr┤® */(ioexception3.toString());
            }
         } catch (Throwable throwable) {
            if (inputstream != null) {
               try {
                  inputstream.close();
               } catch (IOException ioexception1) {
                  ioexception1.printStackTrace();
                  throw throwable;
               }

               throw throwable;
            }

            throw throwable;
         }

         if (inputstream != null) {
            try {
               inputstream.close();
            } catch (IOException ioexception) {
               ioexception.printStackTrace();
            }
         }

         return null;
      }

      if (inputstream != null) {
         try {
            inputstream.close();
            return sprpdja;
         } catch (IOException ioexception2) {
            ioexception2.printStackTrace();
         }
      }

      return sprpdja;
   }

   @Override
   public Object[] spr_u2449__u2018_/* $VF was: spr⑉‘ */(boolean i) {
      return sprudia.spr_u2511__u25D0_/* $VF was: spr┑◐ */(this, spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(Object.class));
   }

   public sprthia[] spr_u2524__u00AC_/* $VF was: spr┤¬ */() {
      throw new UnsupportedOperationException();
   }

   public sprthia spr_u2517__u2242__uFEFF__u2014_/* $VF was: spr┗≂﻿— */(String s) throws FileNotFoundException {
      if (s == null) {
         throw new IllegalArgumentException();
      }

      if ("".equals(s)) {
         throw new IllegalArgumentException();
      }

      sprthia[] asprthia;
      int i = (asprthia = this.spr_u2524__u00AC_/* $VF was: spr┤¬ */()).length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         sprthia sprthia;
         if ((sprthia = asprthia[j]).spr_u250C__u2243__uFEFF__u2014_/* $VF was: spr┌≃﻿— */().equals(s)) {
            return sprthia;
         }
      }

      throw new FileNotFoundException();
   }

   public static sprllia spr_u2532__u2242__uFEFF__u2014_/* $VF was: spr┲≂﻿— */() {
      return spr_u2031_;
   }

   @Override
   public boolean spr_u253A__u2018_/* $VF was: spr┺‘ */(sprvfia sprvfia, boolean i) {
      throw new UnsupportedOperationException();
   }

   public String spr_u2551__u250C_/* $VF was: spr║┌ */() {
      return sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010q");
   }

   public File spr_u2046__u2242__uFEFF__u2014_/* $VF was: spr⁆≂﻿— */(String s) throws URISyntaxException {
      return new File(new URI(Thread.currentThread().getContextClassLoader().getResource(s).toString()));
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public spreen spr_u232C__u2243__uFEFF__u2014_/* $VF was: spr⌬≃﻿— */(String s) {
      InputStream inputstream = null;

      sprpdja sprpdja;
      label83: {
         try {
            try {
               sprpdja = com.spire.presentation.packages.sprpdja.spr_u253A__u2326__uFEFF__u2014_/* $VF was: spr┺⌦﻿— */(inputstream = Thread.currentThread().getContextClassLoader().getResourceAsStream(s));
               break label83;
            } catch (IOException ioexception3) {
               sprvsca.spr_u2524__u00AE_/* $VF was: spr┤® */(ioexception3.toString());
            }
         } catch (Throwable throwable) {
            if (inputstream != null) {
               try {
                  inputstream.close();
               } catch (IOException ioexception1) {
                  ioexception1.printStackTrace();
                  throw throwable;
               }

               throw throwable;
            }

            throw throwable;
         }

         if (inputstream != null) {
            try {
               inputstream.close();
            } catch (IOException ioexception) {
               ioexception.printStackTrace();
            }
         }

         return null;
      }

      if (inputstream != null) {
         try {
            inputstream.close();
            return sprpdja;
         } catch (IOException ioexception2) {
            ioexception2.printStackTrace();
         }
      }

      return sprpdja;
   }
}
