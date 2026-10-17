package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprhbn;
import com.spire.presentation.packages.sprkn;
import com.spire.presentation.packages.sprmfn;
import com.spire.presentation.packages.sprose;
import com.spire.presentation.packages.sprqyo;
import com.spire.presentation.packages.sprxgf;
import java.io.IOException;
import java.io.InputStream;

public class sprgcn implements sprkn {
   private final sprmfn spr_u201D_;
   private int spr_u2031_ = 0;

   @Override
   public int spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() throws IOException {
      return sprgbf.spr_u2557__u222D_/* $VF was: spr╗∭ */(this.spr_u201D_.spr_u21C7_/* $VF was: spr⇇ */());
   }

   @Override
   public InputStream spr_u25A7_/* $VF was: spr▧ */() throws IOException {
      return this.spr_u2513__u2502_/* $VF was: spr┓│ */(false);
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      try {
         return this.spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */();
      } catch (IOException ioexception) {
         throw new sprhbn(
            new StringBuilder()
               .insert(
                  0,
                  sprqyo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0011%\u001d\u0012;\u000f(\u001e1\u00056J;\u00056\u001c=\u0018,\u00036\rx\u0019,\u0018=\u000b5J,\u0005x\b!\u001e=J9\u0018*\u000b!Px"
                  )
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public sprgcn(sprmfn sprmfn) {
      this.spr_u201D_ = sprmfn;
   }

   @Override
   public InputStream spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */() throws IOException {
      return this.spr_u2513__u2502_/* $VF was: spr┓│ */(true);
   }

   private /* synthetic */ InputStream spr_u2513__u2502_(boolean arg0) throws IOException {
        int n = this.spr_u201D_.spr_u257A__u21C6_();
        if (n < 1) {
            throw new IllegalStateException(sprqyo.spr_u2156__u201C_((String)"\t7\u0004,\u000f6\u001ex\u0005;\u001e=\u001e+J;\u000b6\u00047\u001ex\b=J=\u0007(\u001e!"));
        }
        sprgcn sprgcn2 = this;
        sprgcn2.spr_u2031_ = sprgcn2.spr_u201D_.read();
        if (sprgcn2.spr_u2031_ > 0) {
            if (n < 2) {
                throw new IllegalStateException(sprose.spr_u2156__u201C_((String)"7l?fme(g*}%))h9hm~$}%)#f#$7l?fmy,mmk$}>"));
            }
            if (this.spr_u2031_ > 7) {
                throw new IllegalStateException(sprqyo.spr_u2156__u201C_((String)"\u001a9\u000ex\b1\u001e+J;\u000b6\u00047\u001ex\b=J?\u0018=\u000b,\u000f*J,\u00029\u0004x]x\u0005*J4\u000f+\u0019x\u001e0\u000b6Jh"));
            }
            if (arg0) {
                throw new IOException(new StringBuilder().insert(0, sprose.spr_u2156__u201C_((String)"(q=l.}(mmf.}(}`h!`*g(mmk$}>}?`#na)/|9)+f8g))=h)K$}>3m")).append(this.spr_u2031_).toString());
            }
        }
        return this.spr_u201D_;
    }
}
