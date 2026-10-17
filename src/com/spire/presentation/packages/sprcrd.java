package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class sprcrd extends sprgzd {
   public sprmpd spr_u2581__u21A0_/* $VF was: spr▁↠ */(sprql sprql, sprha sprha, sprpa sprpa) throws sprlqd {
      sprlre sprlre = new sprlre();
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2013_.iterator();

      while (iterator1.hasNext()) {
         sprvn sprvn = (sprvn)iterator.next();
         iterator1 = iterator;
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprvn.spr_u2595__uFEFF__u2014_/* $VF was: spr▕﻿— */(sprha.spr_u2447_/* $VF was: spr⑇ */()));
      }

      sprlle sprlle;
      if (sprpa != null) {
         sprnle sprnlex;
         try {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            spruva spruva = new spruva(sprpa.spr_u233C_/* $VF was: spr⌼ */(), bytearrayoutputstream);
            sprql.spr_u21AE__uFEFF__u2014_/* $VF was: spr↮﻿— */(spruva);
            spruva.close();
            sprnlex = new sprnle(bytearrayoutputstream.toByteArray());
         } catch (IOException ioexception2) {
            throw new sprlqd(
               new StringBuilder()
                  .insert(0, sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("jU~Ys^?Op\u001bo^m]pIr\u001b{Rx^lO?X~W|NsZkRpU%\u001b"))
                  .append(ioexception2.getMessage())
                  .toString(),
               ioexception2
            );
         }

         Map map = this.spr_u2538__u21A0_/* $VF was: spr┸↠ */(sprql.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), sprpa.spr_u250C_/* $VF was: spr┌ */(), sprpa.spr_u2525_/* $VF was: spr┥ */());
         if (this.spr_u2031_ == null) {
            this.spr_u2031_ = new sprrud();
         }

         sprcwe sprcwe = new sprcwe(this.spr_u2031_.spr_u2242_/* $VF was: spr≂ */(Collections.unmodifiableMap(map)).spr_u251F__u21C7_/* $VF was: spr┟⇇ */());

         sprlqe sprlqex;
         try {
            OutputStream outputstream = sprha.spr_u233C_/* $VF was: spr⌼ */();
            outputstream.write(sprcwe.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
            outputstream.close();
            sprlqex = new sprlqe(sprha.spr_u2444_/* $VF was: spr⑄ */());
         } catch (IOException ioexception1) {
            throw new sprlqd(sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("omipzaczd5npizn|dr*tfregcabx*ekgkxoaogy;"), ioexception1);
         }

         sprgve sprgvex = this.spr_u201D_ != null
            ? new sprgve(this.spr_u201D_.spr_u2242_/* $VF was: spr≂ */(Collections.unmodifiableMap(map)).spr_u251F__u21C7_/* $VF was: spr┟⇇ */())
            : null;
         sprnte sprntex = new sprnte(sprgl.spr_u2019_, sprnlex);
         sprlle = new sprlle(this.spr_u2023_, new sprcwe(sprlre), sprha.spr_u250C_/* $VF was: spr┌ */(), sprpa.spr_u250C_/* $VF was: spr┌ */(), sprntex, sprcwe, sprlqex, sprgvex);
      } else {
         sprnle sprnle;
         sprlqe sprlqe;
         try {
            ByteArrayOutputStream bytearrayoutputstream1 = new ByteArrayOutputStream();
            spruva spruvax = new spruva(bytearrayoutputstream1, sprha.spr_u233C_/* $VF was: spr⌼ */());
            sprql.spr_u21AE__uFEFF__u2014_/* $VF was: spr↮﻿— */(spruvax);
            spruvax.close();
            sprnle = new sprnle(bytearrayoutputstream1.toByteArray());
            sprlqe = new sprlqe(sprha.spr_u2444_/* $VF was: spr⑄ */());
         } catch (IOException ioexception) {
            throw new sprlqd(sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("zC|^oOvTq\u001b{^|T{Rq\\?Zs\\pIvOwV?K~I~VzOzIl\u0015"), ioexception);
         }

         sprgve sprgve = this.spr_u201D_ != null ? new sprgve(this.spr_u201D_.spr_u2242_/* $VF was: spr≂ */(new HashMap()).spr_u251F__u21C7_/* $VF was: spr┟⇇ */()) : null;
         sprnte sprnte = new sprnte(sprgl.spr_u2019_, sprnle);
         sprlle = new sprlle(this.spr_u2023_, new sprcwe(sprlre), sprha.spr_u250C_/* $VF was: spr┌ */(), null, sprnte, null, sprlqe, sprgve);
      }

      sprnte sprntexx = new sprnte(sprgl.spr_u201C_, sprlle);
      return new sprmpd(sprntexx, new sprupd(this, sprpa));
   }

   public sprmpd spr_u2594__u21A1_/* $VF was: spr▔↡ */(sprql sprql, sprha sprha) throws sprlqd {
      return this.spr_u2581__u21A0_/* $VF was: spr▁↠ */(sprql, sprha, null);
   }
}
