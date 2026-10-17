package com.spire.presentation.packages;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;

public abstract class sprhfq<T> {
   public abstract void spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp sprwzp, T t) throws IOException;

   public final T spr_u2503__u2532_/* $VF was: spr┃┲ */(sprrbq sprrbq) {
      try {
         sprajq sprajq = new sprajq(sprrbq);
         return this.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprajq);
      } catch (IOException ioexception) {
         throw new sprfdq(ioexception);
      }
   }

   public final sprhfq<T> spr_u252E__u00AE_/* $VF was: spr┮® */() {
      return new sprleq(this);
   }

   public final sprrbq spr_u253C__u2532_/* $VF was: spr┼┲ */(T object) {
      try {
         sprqfq sprqfq = new sprqfq();
         this.spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprqfq, (T)object);
         return sprqfq.spr_u2500_/* $VF was: spr─ */();
      } catch (IOException ioexception) {
         throw new sprfdq(ioexception);
      }
   }

   public final void spr_u251D__u2532_/* $VF was: spr┝┲ */(Writer writer, T object) throws IOException {
      sprwzp sprwzp = new sprwzp(writer);
      this.spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp, (T)object);
   }

   public abstract T spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException;

   public final T spr_u2121__u2532_/* $VF was: spr℡┲ */(String s) throws IOException {
      return this.spr_u2534__u2532_/* $VF was: spr┴┲ */(new StringReader(s));
   }

   public final String spr_u2550__u2532_/* $VF was: spr═┲ */(T object) {
      StringWriter stringwriter = new StringWriter();

      try {
         this.spr_u251D__u2532_/* $VF was: spr┝┲ */(stringwriter, (T)object);
      } catch (IOException ioexception) {
         throw new AssertionError(ioexception);
      }

      return stringwriter.toString();
   }

   public final T spr_u2534__u2532_/* $VF was: spr┴┲ */(Reader reader) throws IOException {
      sprndq sprndq = new sprndq(reader);
      return this.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq);
   }
}
