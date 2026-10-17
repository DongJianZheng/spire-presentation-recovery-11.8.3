package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class sprsfq implements Iterator<sprrbq> {
   private final sprndq spr_u201D_;
   private final Object spr_u2031_;

   public sprsfq(String s) {
      this(new StringReader(s));
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean hasNext() {
      Object object = this.spr_u2031_;
      synchronized (this.spr_u2031_) {
         boolean flag;
         Object object1;
         label28: {
            try {
               if (this.spr_u201D_.spr_u2579__u2506_/* $VF was: spr╹┆ */() != sprijq.spr_u203C_) {
                  flag = true;
                  object1 = object;
                  break label28;
               }

               flag = false;
            } catch (sprtbq sprtbq) {
               throw new spricq(sprtbq);
            } catch (IOException ioexception) {
               throw new sprfdq(ioexception);
            }

            object1 = object;
         }

         // $VF: monitorexit
         return flag;
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   public sprrbq spr_u253A__u2536_/* $VF was: spr┺┶ */() throws sprziq {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      }

      try {
         return sprggq.spr_u251E__u2532_/* $VF was: spr┞┲ */(this.spr_u201D_);
      } catch (StackOverflowError stackoverflowerror) {
         throw new sprziq(
            sprbkn.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0002C\u000fO\u0007\n\u0013K\u0011Y\nD\u0004\n)y,dCY\f_\u0011I\u0006\n\u0017EC`\u0010E\r"), stackoverflowerror
         );
      } catch (OutOfMemoryError outofmemoryerror) {
         throw new sprziq(
            sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("?A\u0010L\u001cDYP\u0018R\nI\u0017GYj*o7\u0000\nO\fR\u001aEYT\u0016\u00003S\u0016N"), outofmemoryerror
         );
      } catch (sprziq sprziq) {
         throw sprziq.getCause() instanceof EOFException ? new NoSuchElementException() : sprziq;
      }
   }

   public sprsfq(Reader reader) {
      this.spr_u201D_ = new sprndq(reader);
      this.spr_u201D_.spr_u2102__u2533_/* $VF was: sprℂ┳ */(true);
      this.spr_u2031_ = new Object();
   }

   @Override
   public sprrbq next() {
      return this.spr_u253A__u2536_();
   }
}
