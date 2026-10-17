package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Hashtable;

public final class sprsbd {
   private sprbbd spr_u2020_;
   private byte[] spr_u2026_;
   private int spr_u203C_ = -1;
   private short spr_u201D_ = -1;
   private byte[] spr_u2031_;

   public sprsbd spr_u250C__uFE34_/* $VF was: spr┌︴ */(int i) {
      this.spr_u203C_ = i;
      return this;
   }

   public sprsbd spr_u21C6__uFE3B_/* $VF was: spr⇆︻ */(short i) {
      this.spr_u201D_ = (short)i;
      return this;
   }

   public spruuc spr_u2535__u2013_/* $VF was: spr┵– */() {
      this.spr_u250F__uFE3B_/* $VF was: spr┏︻ */(this.spr_u203C_ >= 0, sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("~&m'x=N:t;x"));
      this.spr_u250F__uFE3B_/* $VF was: spr┏︻ */(
         this.spr_u201D_ >= 0, sprsdn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014@\u001a_\u0005J\u0004\\\u001e@\u0019n\u001bH\u0018]\u001e[\u001fB")
      );
      this.spr_u250F__uFE3B_/* $VF was: spr┏︻ */(this.spr_u2026_ != null, sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"|<i*o\u001cx,o*i"));
      return new spruuc(this.spr_u203C_, this.spr_u201D_, this.spr_u2026_, this.spr_u2020_, this.spr_u2031_, null);
   }

   public sprsbd spr_u2026__uFE3B_/* $VF was: spr…︻ */(byte[] abyte) {
      this.spr_u2026_ = abyte;
      return this;
   }

   public sprsbd() {
      this.spr_u2026_ = null;
      this.spr_u2020_ = null;
      this.spr_u2031_ = null;
   }

   public sprsbd spr_u2587__uFE34_/* $VF was: spr▇︴ */(Hashtable hashtable) throws IOException {
      if (hashtable == null) {
         this.spr_u2031_ = null;
         return this;
      } else {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         sprkxc.spr_u258D__u2023_/* $VF was: spr▍‣ */(bytearrayoutputstream, hashtable);
         this.spr_u2031_ = bytearrayoutputstream.toByteArray();
         return this;
      }
   }

   public sprsbd spr_u2528__uFE34_/* $VF was: spr┨︴ */(sprbbd sprbbd) {
      this.spr_u2020_ = sprbbd;
      return this;
   }

   private void spr_u250F__uFE3B_(boolean arg0, String arg1) {
      if (!arg0) {
         throw new IllegalStateException((new StringBuilder()).insert(0, sprdnaa.spr_u2156__u201C_("\u001dx>h&o*yon*n<t som.o.p*i*oo:")).append(arg1).append(sprsdn.spr_u2156__u201C_("P\u000f\u0019@\u0003\u000f\u0014@\u0019I\u001eH\u0002]\u0012K")).toString());
      }
   }
}
