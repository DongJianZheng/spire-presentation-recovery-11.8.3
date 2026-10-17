package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class sprkbh implements sprse<sprkah> {
   private static final Logger spr_u203C_ = Logger.getLogger(sprkbh.class.getName());
   public List<sprkah> spr_u201D_ = new ArrayList<>();
   public sprxam spr_u2031_;

   public Iterator<sprkah> spr_u2524__u232C_/* $VF was: spr┤⌬ */() {
      return this.spr_u201D_.iterator();
   }

   public sprkah spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u201D_.get(i);
   }

   @Override
   public Iterator<sprkah> iterator() {
      return this.spr_u2524__u232C_/* $VF was: spr┤⌬ */();
   }

   public sprkbh(InputStream inputstream) throws IOException {
      this(sprnqg.spr_u232D__u2326_/* $VF was: spr⌭⌦ */(inputstream, 1, 3));
   }

   public sprlah spr_u2247__u232C_/* $VF was: spr≇⌬ */() {
      return new sprlah(this.spr_u2031_);
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u201D_.size();
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u201D_.isEmpty();
   }

   public sprkbh(sprmam sprmam) throws IOException {
      ArrayList arraylist = new ArrayList();

      label45:
      while (true) {
         for (sprmam sprmamx = sprmam; sprmamx.spr_u2121__u246B_/* $VF was: spr℡⑫ */() == 1 || sprmam.spr_u2121__u246B_/* $VF was: spr℡⑫ */() == 3; sprmamx = sprmam) {
            try {
               arraylist.add(sprmam.spr_u2446__u2476_/* $VF was: spr⑆⑶ */());
            } catch (sprwhm sprwhm) {
               if (spr_u203C_.isLoggable(Level.FINE)) {
                  spr_u203C_.fine(
                     new StringBuilder()
                        .insert(0, sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("l:v!o8q6?$q:q>h??\"z\"l8p??!~2t4kk?"))
                        .append(sprwhm.getMessage())
                        .toString()
                  );
               }
               continue label45;
            }
         }

         sprtzl sprtzl;
         if (!((sprtzl = sprmam.spr_u2446__u2476_/* $VF was: spr⑆⑶ */()) instanceof sprxam)) {
            throw new IOException(
               new StringBuilder().insert(0, sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("S:C,V1E C0\u0006$G7M1RtO:\u0006'R&C5Kn\u0006")).append(sprtzl).toString()
            );
         }

         this.spr_u2031_ = (sprxam)sprtzl;

         int i;
         for (int j = i = 0; j != arraylist.size(); j = ++i) {
            if (arraylist.get(i) instanceof sprjem) {
               this.spr_u201D_.add(new sprutg((sprjem)arraylist.get(i), this.spr_u2031_));
            } else {
               this.spr_u201D_.add(new sprgzg((sprmim)arraylist.get(i), this.spr_u2031_));
            }
         }

         return;
      }
   }

   public sprkbh(byte[] abyte) throws IOException {
      this(sprnqg.spr_u232D__u2326_/* $VF was: spr⌭⌦ */(new ByteArrayInputStream(abyte), 1, 3));
   }

   public boolean spr_u3020__u232B_/* $VF was: spr〠⌫ */() {
      return this.spr_u2031_ instanceof sproam;
   }
}
