package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbx;
import com.spire.presentation.packages.sprfpk;
import com.spire.presentation.packages.sprhp;
import com.spire.presentation.packages.sprjcf;
import com.spire.presentation.packages.sprkfk;
import com.spire.presentation.packages.sprkt;
import com.spire.presentation.packages.sprkyp;
import com.spire.presentation.packages.sprmnk;
import com.spire.presentation.packages.spruaz;
import com.spire.presentation.packages.sprujk;
import com.spire.presentation.packages.sprvnk;
import java.util.Map;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;
import java.util.Map.Entry;

public class sprdkk implements sprkt {
   private final sprbx spr_u203C_;
   private static final Charset spr_u201D_ = Charset.forName("UTF-8");
   private static byte[] spr_u2031_;

   static {
      byte[] abyte = new byte[2];
      boolean flag = true;
      abyte[0] = 13;
      abyte[1] = 10;
      spr_u2031_ = abyte;
   }

   public com.spire.presentation.packages.sprvnk spr_u2528__u2446_(com.spire.presentation.packages.sprfpk arg0) throws java.io.IOException {
      java.lang.Object recoveredValue0 = null;
      int recoveredValue1 = ((com.spire.presentation.packages.sprfpk)(arg0)).spr_u2022__u2446_();
      if (recoveredValue1 < 300) {
         if (recoveredValue0 == null) {
            return (com.spire.presentation.packages.sprvnk)((com.spire.presentation.packages.sprvnk)(recoveredValue0));
         } else {
            ((com.spire.presentation.packages.sprfpk)(arg0)).spr_u222C__uFEFF__u2014_();
            return (com.spire.presentation.packages.sprvnk)((com.spire.presentation.packages.sprvnk)(recoveredValue0));
         }
      } else {
         int recoveredValue2 = ((com.spire.presentation.packages.sprfpk)(arg0)).spr_u2022__u2446_();
         if (recoveredValue2 > 399) {
            if (recoveredValue0 == null) {
               return (com.spire.presentation.packages.sprvnk)((com.spire.presentation.packages.sprvnk)(recoveredValue0));
            } else {
               ((com.spire.presentation.packages.sprfpk)(arg0)).spr_u222C__uFEFF__u2014_();
               return (com.spire.presentation.packages.sprvnk)((com.spire.presentation.packages.sprvnk)(recoveredValue0));
            }
         } else {
            int recoveredValue3 = ((com.spire.presentation.packages.sprfpk)(arg0)).spr_u2022__u2446_();
            switch (recoveredValue3) {
               case 301: case 302: case 303: case 306: case 307: {
               com.spire.presentation.packages.sprfpk recoveredValue4 = (com.spire.presentation.packages.sprfpk)(arg0);
               looprecoveredValue5: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprfpk recoveredValue6 = (com.spire.presentation.packages.sprfpk)(recoveredValue4);
                     recoveredValue4 = recoveredValue6;
                     continue looprecoveredValue5;
                  } else {
                     java.lang.String recoveredValue7 = "=@\u0012N\u0005F\u001eA";
                     java.lang.String recoveredValue8 = com.spire.presentation.packages.spruaz.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
                     java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprfpk)(recoveredValue4)).spr_u21C7__u2446_((java.lang.String)(recoveredValue8));
                     java.lang.String recoveredValue10 = recoveredValue9;
                     java.lang.String recoveredValue11 = "";
                     boolean recoveredValue12 = ((java.lang.String)(recoveredValue11)).equals((java.lang.Object)(recoveredValue10));
                     if (!((recoveredValue12 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprkfk recoveredValue25 = new com.spire.presentation.packages.sprkfk((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkyp.spr_u2156__u201C_((java.lang.String)(("&\u0013\u0010\u001f\u0006\u0013\u0017\u0002T\u0005\u0000\u0017\u0000\u0003\u0007V\u0000\u000f\u0004\u0013NV"))))))))).append((int)((((com.spire.presentation.packages.sprfpk)(arg0)).spr_u2022__u2446_())))))).append((java.lang.String)((com.spire.presentation.packages.spruaz.spr_u2156__u201C_((java.lang.String)(("\u000f\u0013Z\u0005\u000f\u001f@QC\u001eL\u0010[\u0018@\u001f\u000f\u0019J\u0010K\u0014]"))))))))).toString())));
                        throw recoveredValue25;
                     }
                     com.spire.presentation.packages.sprmnk recoveredValue28 = new com.spire.presentation.packages.sprmnk((com.spire.presentation.packages.sprvnk)((((com.spire.presentation.packages.sprfpk)(arg0)).spr_u2520__u2444_())));
                     com.spire.presentation.packages.sprmnk recoveredValue29 = recoveredValue28;
                     java.lang.String recoveredValue30 = "http";
                     boolean recoveredValue31 = ((java.lang.String)(recoveredValue10)).startsWith((java.lang.String)(recoveredValue30));
                     if ((recoveredValue31 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprvnk recoveredValue32 = ((com.spire.presentation.packages.sprfpk)(arg0)).spr_u2520__u2444_();
                        java.net.URL recoveredValue33 = ((com.spire.presentation.packages.sprvnk)(recoveredValue32)).spr_uFE3C__u2023_();
                        java.net.URL recoveredValue34 = recoveredValue33;
                        java.net.URL recoveredValue39 = new java.net.URL((java.lang.String)((((java.net.URL)(recoveredValue34)).getProtocol())), (java.lang.String)((((java.net.URL)(recoveredValue34)).getHost())), (int)((((java.net.URL)(recoveredValue34)).getPort())), (java.lang.String)(recoveredValue10));
                        com.spire.presentation.packages.sprmnk recoveredValue40 = ((com.spire.presentation.packages.sprmnk)(recoveredValue29)).spr_u2545__u2444_((java.net.URL)(recoveredValue39));
                        com.spire.presentation.packages.sprvnk recoveredValue41 = ((com.spire.presentation.packages.sprmnk)(recoveredValue40)).spr_u2535__u2013_();
                        com.spire.presentation.packages.sprvnk recoveredValue42 = recoveredValue41;
                        if (recoveredValue41 == null) {
                           return (com.spire.presentation.packages.sprvnk)(recoveredValue42);
                        } else {
                           ((com.spire.presentation.packages.sprfpk)(arg0)).spr_u222C__uFEFF__u2014_();
                           return (com.spire.presentation.packages.sprvnk)(recoveredValue42);
                        }
                     } else {
                        java.net.URL recoveredValue44 = new java.net.URL((java.lang.String)(recoveredValue10));
                        com.spire.presentation.packages.sprmnk recoveredValue45 = ((com.spire.presentation.packages.sprmnk)(recoveredValue29)).spr_u2545__u2444_((java.net.URL)(recoveredValue44));
                        com.spire.presentation.packages.sprvnk recoveredValue46 = ((com.spire.presentation.packages.sprmnk)(recoveredValue45)).spr_u2535__u2013_();
                        com.spire.presentation.packages.sprvnk recoveredValue47 = recoveredValue46;
                        if (recoveredValue46 == null) {
                           return (com.spire.presentation.packages.sprvnk)(recoveredValue47);
                        } else {
                           ((com.spire.presentation.packages.sprfpk)(arg0)).spr_u222C__uFEFF__u2014_();
                           return (com.spire.presentation.packages.sprvnk)(recoveredValue47);
                        }
                     }
                  }
               }
               }
               case 304: case 305: default: {
               com.spire.presentation.packages.sprkfk recoveredValue57 = new com.spire.presentation.packages.sprkfk((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkyp.spr_u2156__u201C_((java.lang.String)(("5\u0018\u001f\u0011\u0018\u0000V\u0010\u0019\u0011\u0005T\u0018\u001b\u0002T\u001e\u0015\u0018\u0010\u001a\u0011V\u001c\u0002\u0000\u0006T\u0005\u0000\u0017\u0000\u0003\u0007V\u0017\u0019\u0010\u0013NV"))))))))).append((int)((((com.spire.presentation.packages.sprfpk)(arg0)).spr_u2022__u2446_())))))).toString())));
               throw recoveredValue57;
               }
            }
         }
      }
   }

   public sprdkk(sprbx sprbx) {
      this.spr_u203C_ = sprbx;
   }

   public sprfpk spr_u253E__u2444_/* $VF was: spr┾⑄ */(sprvnk sprvnk) throws IOException {
      sprfpk sprfpk = null;
      sprhp sprhp = null;

      try {
         sprhp = this.spr_u203C_.spr_u21C6__u2013_/* $VF was: spr⇆– */(sprvnk.spr_uFE3C__u2023_/* $VF was: spr︼‣ */().getHost(), sprvnk.spr_uFE3C__u2023_/* $VF was: spr︼‣ */().getPort());
         if (sprvnk.spr_u2522__u2444_/* $VF was: spr┢⑄ */() != null) {
            sprvnk = sprvnk.spr_u2522__u2444_/* $VF was: spr┢⑄ */().spr_u2532__u2013_/* $VF was: spr┲– */(sprhp, sprvnk);
         }

         OutputStream outputstream = null;
         Set set;
         if (!(set = sprjcf.spr_u2247__u222C_/* $VF was: spr≇∬ */(
                  spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0012@\u001c\u0001\u0002_\u0018]\u0014\u0001\u0001\\\u001c@\u0015J\u001d\u0001\u0002J\u0012Z\u0003F\u0005V_K\u0014M\u0004H_J\u0002["
                  )
               ))
               .contains(sprkyp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0003\u0000\u0006\u0001\u0002"))
            && !set.contains("all")) {
            outputstream = sprhp.spr_u233C_/* $VF was: spr⌼ */();
         } else {
            outputstream = new sprujk(sprhp.spr_u233C_/* $VF was: spr⌼ */());
         }

         String s = new StringBuilder()
            .insert(0, sprvnk.spr_uFE3C__u2023_/* $VF was: spr︼‣ */().getPath())
            .append(sprvnk.spr_uFE3C__u2023_/* $VF was: spr︼‣ */().getQuery() != null ? sprvnk.spr_uFE3C__u2023_/* $VF was: spr︼‣ */().getQuery() : "")
            .toString();
         sprmnk sprmnk = new sprmnk(sprvnk);
         if (!sprvnk.spr_u2540__u201D_/* $VF was: spr╀” */().containsKey(spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("2@\u001fA\u0014L\u0005F\u001eA"))) {
            sprmnk.spr_u250F__u2446_/* $VF was: spr┏⑆ */(sprkyp.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u0019\u001a\u0018\u0011\u0015\u0000\u001f\u001b\u0018"), "close");
         }

         URL url;
         sprmnk sprmnkx;
         if ((url = sprvnk.spr_uFE3C__u2023_/* $VF was: spr︼‣ */()).getPort() > -1) {
            String s2 = spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("9@\u0002[");
            String s3 = sprkyp.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0007LQ\u0012");
            Object[] aobject = new Object[2];
            boolean flag = true;
            aobject[0] = url.getHost();
            aobject[1] = url.getPort();
            sprmnk.spr_u2327__u2446_/* $VF was: spr⌧⑆ */(s2, String.format(s3, aobject));
            sprmnkx = sprmnk;
         } else {
            sprmnkx = sprmnk;
            sprmnk.spr_u2327__u2446_/* $VF was: spr⌧⑆ */(spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("9@\u0002["), url.getHost());
         }

         sprvnk sprvnkx = sprmnkx.spr_u2535__u2013_/* $VF was: spr┵– */();
         spr_u2525__u2444_/* $VF was: spr┥⑄ */(outputstream, sprvnkx.spr_u2551__u2446_/* $VF was: spr║⑆ */() + " " + s + sprkyp.spr_u2156__u201C_/* $VF was: spr⅖“ */("V<\" &[GZG"));
         Iterator iterator = sprvnkx.spr_u2540__u201D_/* $VF was: spr╀” */().entrySet().iterator();

         while (iterator.hasNext()) {
            Entry entry;
            String[] astring = (String[])(entry = (Entry)iterator.next()).getValue();

            int i;
            for (int j = i = 0; j != astring.length; j = i) {
               StringBuilder stringbuilder = new StringBuilder().append((String)entry.getKey()).append(": ");
               String s1 = astring[i];
               i++;
               spr_u2525__u2444_/* $VF was: spr┥⑄ */(outputstream, stringbuilder.append(s1).toString());
            }
         }

         outputstream.write(spr_u2031_);
         outputstream.flush();
         sprvnkx.spr_u258F__u2446_/* $VF was: spr▏⑆ */(outputstream);
         outputstream.flush();
         return sprvnkx.spr_u00AE__u2446_/* $VF was: spr®⑆ */() != null
            ? (sprfpk = sprvnkx.spr_u00AE__u2446_/* $VF was: spr®⑆ */().spr_u2556__u2013_/* $VF was: spr╖– */(sprvnkx, sprhp))
            : (sprfpk = new sprfpk(sprvnkx, sprhp));
      } finally {
         if (sprhp != null && sprfpk == null) {
            sprhp.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   @Override
   public sprfpk spr_u3180__u2013_/* $VF was: sprㆀ– */(sprvnk sprvnk) throws IOException {
      sprfpk sprfpk = null;
      sprvnk sprvnkx = sprvnk;
      int i = 15;

      while ((sprvnkx = this.spr_u2528__u2446_/* $VF was: spr┨⑆ */(sprfpk = this.spr_u253E__u2444_/* $VF was: spr┾⑄ */(sprvnkx))) != null) {
         if (--i <= 0) {
            break;
         }
      }

      if (i == 0) {
         throw new sprkfk(spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("%@\u001e\u000f\u001cN\u001fVQ]\u0014K\u0018]\u0014L\u0005\\_\u0001"));
      } else {
         return sprfpk;
      }
   }

   private static /* synthetic */ void spr_u2525__u2444_(OutputStream arg0, String arg1) throws IOException {
        OutputStream outputStream = arg0;
        outputStream.write(arg1.getBytes());
        outputStream.write(spr_u2031_);
    }
}
