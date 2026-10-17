package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import javax.naming.Binding;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;

public class sprtrl implements sprgr {
   public final java.lang.String spr_u203C_;
   public final java.util.Hashtable spr_u201D_;
   public final sprfsl spr_u2031_;

   @Override
   public List spr_u2510__u2013_/* $VF was: spr┐– */() throws sprixl {
      ArrayList arraylist = new ArrayList();

      try {
         InitialDirContext initialdircontext = new InitialDirContext(this.spr_u201D_);
         if (this.spr_u203C_.indexOf(sprqega.spr_u2156__u201C_/* $VF was: spr⅖“ */("Vgd}dqjq{`'")) > 0) {
            String s3 = this.spr_u203C_;
            String[] astring1 = new String[1];
            boolean flag1 = true;
            astring1[0] = "53";
            Attribute attribute;
            if ((attribute = initialdircontext.getAttributes(s3, astring1).get("53")) != null) {
               sprfsl.spr_u2587__u2476_/* $VF was: spr▇⑶ */(this.spr_u2031_, arraylist, this.spr_u203C_, attribute);
            }
         } else {
            NamingEnumeration namingenumeration = initialdircontext.listBindings(
               new StringBuilder().insert(0, sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u000f]\u0015]\u0019S\u0019B\b\u001e")).append(this.spr_u203C_).toString()
            );

            while (namingenumeration.hasMore()) {
               DirContext dircontext;
               String s = (dircontext = (DirContext)((Binding)namingenumeration.next()).getObject())
                  .getNameInNamespace()
                  .substring(1, dircontext.getNameInNamespace().length() - 1);
               String[] astring = new String[1];
               boolean flag = true;
               astring[0] = "53";
               Attribute attribute1;
               if ((attribute1 = initialdircontext.getAttributes(s, astring).get("53")) != null) {
                  String s1 = dircontext.getNameInNamespace();
                  String s2 = s1.substring(1, s1.length() - 1);
                  sprfsl.spr_u2587__u2476_/* $VF was: spr▇⑶ */(this.spr_u2031_, arraylist, s2, attribute1);
               }
            }
         }

         return arraylist;
      } catch (NamingException namingexception) {
         throw new sprixl(
            new StringBuilder().insert(0, sprqega.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qqwld}}fz)plue}gs)c``a4MZZ.)")).append(namingexception.getMessage()).toString(),
            namingexception
         );
      }
   }

   public sprtrl(sprfsl sprfsl, Hashtable hashtable, String s) {
      this.spr_u2031_ = sprfsl;
      this.spr_u201D_ = hashtable;
      this.spr_u203C_ = s;
   }
}
