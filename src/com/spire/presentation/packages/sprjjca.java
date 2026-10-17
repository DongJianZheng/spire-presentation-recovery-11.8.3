package com.spire.presentation.packages;

import java.util.Arrays;
import javax.imageio.metadata.IIOInvalidTreeException;
import javax.imageio.metadata.IIOMetadata;
import org.w3c.dom.Node;

public abstract class sprjjca extends IIOMetadata implements Cloneable {
   public final void spr_u2519__u2157_/* $VF was: spr┙⅗ */(String s) {
      String[] astring;
      if ((astring = this.getMetadataFormatNames()) != null) {
         String[] astring1 = astring;
         int i = astring.length;

         int j;
         for (int k = j = 0; k < i; k = ++j) {
            if (astring1[j].equals(s)) {
               return;
            }
         }
      }

      String s1 = sprbxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y~\u007fe|`cbxuh0j\u007f~}md,~m}i*,2)c.>,Ut`isxuh0c~i0cv,5\u007f");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = s;
      aobject[1] = Arrays.toString(astring);
      throw new IllegalArgumentException(String.format(s1, aobject));
   }

   public final void spr_u2583__u2157_/* $VF was: spr▃⅗ */() {
      if (this.isReadOnly()) {
         throw new IllegalStateException(sprali.spr_u2156__u201C_/* $VF was: spr⅖“ */(" X\u0019\\\t\\\u0019\\MT\u001e\u001d\u001fX\fY@R\u0003Q\u0014"));
      }
   }

   public sprjjca() {
      super(true, null, null, null, null);
   }

   @Override
   public boolean isReadOnly() {
      return true;
   }

   @Override
   public void reset() {
      this.spr_u2583__u2157_/* $VF was: spr▃⅗ */();
   }

   public Node spr_u2531__u2157_/* $VF was: spr┱⅗ */() {
      throw new UnsupportedOperationException(sprbxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("kux^mdefiD~ui"));
   }

   @Override
   public void mergeTree(String s, Node node) throws IIOInvalidTreeException {
      this.spr_u2583__u2157_/* $VF was: spr▃⅗ */();
      this.spr_u2519__u2157_/* $VF was: spr┙⅗ */(s);
      if (!node.getNodeName().equals(s)) {
         throw new IIOInvalidTreeException(
            new StringBuilder().insert(0, sprali.spr_u2156__u201C_/* $VF was: spr⅖“ */("?R\u0002IMP\u0018N\u0019\u001d\u000fXM")).append(s).toString(), node
         );
      }
   }

   @Override
   public Node getAsTree(String s) {
      this.spr_u2519__u2157_/* $VF was: spr┙⅗ */(s);
      if (s.equals(this.nativeMetadataFormatName)) {
         return this.spr_u2531__u2157_/* $VF was: spr┱⅗ */();
      } else {
         return s.equals(sprbxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("fqzqtOe}mwiycO=><")) ? this.getStandardTree() : null;
      }
   }
}
