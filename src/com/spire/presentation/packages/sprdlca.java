package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.StringReader;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import javax.xml.crypto.dom.DOMStructure;
import javax.xml.crypto.dsig.CanonicalizationMethod;
import javax.xml.crypto.dsig.DigestMethod;
import javax.xml.crypto.dsig.Reference;
import javax.xml.crypto.dsig.SignatureMethod;
import javax.xml.crypto.dsig.SignedInfo;
import javax.xml.crypto.dsig.Transform;
import javax.xml.crypto.dsig.XMLSignature;
import javax.xml.crypto.dsig.XMLSignatureFactory;
import javax.xml.crypto.dsig.dom.DOMSignContext;
import javax.xml.crypto.dsig.dom.DOMValidateContext;
import javax.xml.crypto.dsig.keyinfo.KeyInfo;
import javax.xml.crypto.dsig.keyinfo.KeyInfoFactory;
import javax.xml.crypto.dsig.keyinfo.KeyValue;
import javax.xml.crypto.dsig.keyinfo.X509Data;
import javax.xml.crypto.dsig.spec.C14NMethodParameterSpec;
import javax.xml.crypto.dsig.spec.TransformParameterSpec;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

public class sprdlca {
   public Document spr_u254B__u2157_/* $VF was: spr╋⅗ */(String s) {
      try {
         StringReader stringreader = new StringReader(s);
         InputSource inputsource = new InputSource(stringreader);
         DocumentBuilderFactory documentbuilderfactory = DocumentBuilderFactory.newInstance();
         documentbuilderfactory.setNamespaceAware(true);
         return documentbuilderfactory.newDocumentBuilder().parse(inputsource);
      } catch (Exception exception) {
         return null;
      }
   }

   public String spr_u250E__u2157_/* $VF was: spr┎⅗ */(Document document, X509Certificate x509certificate, PrivateKey privatekey) {
      try {
         XMLSignatureFactory a;
         Transform transform = (a = XMLSignatureFactory.getInstance(sprjyk.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u000fc")))
            .newTransform("http://www.w3.org/2000/09/xmldsig#enveloped-signature", (TransformParameterSpec)null);
         DigestMethod digestmethod = a.newDigestMethod("http://www.w3.org/2000/09/xmldsig#sha1", null);
         NodeList nodelist = document.getElementsByTagName(sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\nP\rY\u001c"));
         ArrayList arraylist = new ArrayList();
         Element[] aelement1 = new Element[2];
         boolean flag = true;
         Element[] aelement = aelement1;

         int ax;
         for (int j = ax = 0; j < nodelist.getLength(); j = ax) {
            Node node = nodelist.item(ax);
            aelement[ax] = (Element)node;
            String s = node.getAttributes().getNamedItem("Id").getNodeValue();
            String s1 = new StringBuilder().insert(0, "#").append(s).toString();
            String s2 = sprjyk.spr_u2156__u201C_/* $VF was: spr⅖“ */("(Z4^z\u0001oY7YnYs\u0000/\\'\u0001r\u001ep\u001eo\u001ey\u00018C,J3G'\r\u000fL*K#Z");
            Reference axx = a.newReference(s1, digestmethod, null, s2, null);
            ax++;
            arraylist.add(axx);
         }

         CanonicalizationMethod canonicalizationmethod = a.newCanonicalizationMethod(
            "http://www.w3.org/TR/2001/REC-xml-c14n-20010315", (C14NMethodParameterSpec)null
         );
         SignatureMethod signaturemethod = a.newSignatureMethod("http://www.w3.org/2000/09/xmldsig#rsa-sha1", null);
         SignedInfo signedinfo = a.newSignedInfo(canonicalizationmethod, signaturemethod, arraylist);
         KeyInfoFactory keyinfofactory;
         KeyInfoFactory keyinfofactory1 = keyinfofactory = a.getKeyInfoFactory();
         KeyValue keyvalue = keyinfofactory1.newKeyValue(x509certificate.getPublicKey());
         X509Data x509data = keyinfofactory1.newX509Data(Collections.nCopies(1, x509certificate));
         ArrayList axx;
         (axx = new ArrayList()).add(keyvalue);
         axx.add(x509data);
         KeyInfo keyinfo = keyinfofactory.newKeyInfo(axx);
         XMLSignature xmlsignature = a.newXMLSignature(signedinfo, keyinfo);
         DOMSignContext axxx = new DOMSignContext(privatekey, document.getDocumentElement());
         axxx.setIdAttributeNS(aelement[0], null, "Id");
         axxx.setIdAttributeNS(aelement[1], null, "Id");
         xmlsignature.sign(axxx);
         DOMSource axxxx = new DOMSource(document);
         return this.spr_u2109__u2157_/* $VF was: spr℉⅗ */(axxxx);
      } catch (Exception exception) {
         exception.printStackTrace();
         return "";
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 4;
      int k1 = 3 << 3 ^ 3 ^ 5;
      int l1 = (2 ^ 5) << 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public boolean spr_u2500__u2157_/* $VF was: spr─⅗ */(Document document) {
      NodeList a;
      if ((a = document.getElementsByTagName(sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */(";S\u000fT\tN\u001dH\r"))).getLength() == 0) {
         throw new RuntimeException(sprjyk.spr_u2156__u201C_/* $VF was: spr⅖“ */("m!@.A4\u000e&G.J`})I.O4[2K`K,K-K.Z"));
      }

      try {
         Node node = a.item(0);
         DOMStructure domstructure = new DOMStructure(node);
         XMLSignature ax;
         PublicKey publickey = ((KeyValue)(ax = XMLSignatureFactory.getInstance(sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */(",u%")).unmarshalXMLSignature(domstructure))
               .getKeyInfo()
               .getContent()
               .get(0))
            .getPublicKey();
         ArrayList arraylist = new ArrayList();
         NodeList nodelist1 = node.getChildNodes();

         int axx;
         for (int j = axx = 0; j < nodelist1.getLength(); j = ++axx) {
            Node axxx;
            if ((axxx = nodelist1.item(axx)).getNodeName().equals(sprjyk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fL*K#Z"))) {
               Element element = (Element)axxx.getFirstChild();
               arraylist.add(element);
            }
         }

         if (arraylist.size() != 2) {
            return false;
         }

         DOMValidateContext domvalidatecontext;
         (domvalidatecontext = new DOMValidateContext(publickey, node)).setIdAttributeNS((Element)arraylist.get(0), null, "Id");
         domvalidatecontext.setIdAttributeNS((Element)arraylist.get(1), null, "Id");
         return ax.validate(domvalidatecontext);
      } catch (Exception exception) {
         return false;
      }
   }

   public static X509Certificate spr_u2518__u2158_/* $VF was: spr┘⅘ */(String s, String s1, PrivateKey[] aprivatekey) {
      try {
         FileInputStream fileinputstream = new FileInputStream(s);
         char[] achar;
         if (s1 != null && !s1.trim().equals("")) {
            achar = s1.toCharArray();
         } else {
            achar = null;
         }

         KeyStore a = KeyStore.getInstance(sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */("j#y;\u000bZ"));
         a.load(fileinputstream, achar);
         fileinputstream.close();
         Enumeration enumeration = a.aliases();
         String s2 = null;
         if (enumeration.hasMoreElements()) {
            s2 = (String)enumeration.nextElement();
         }

         aprivatekey[0] = (PrivateKey)a.getKey(s2, achar);
         return (X509Certificate)a.getCertificate(s2);
      } catch (Exception exception) {
         return null;
      }
   }

   public String spr_u2109__u2157_/* $VF was: spr℉⅗ */(DOMSource domsource) {
      try {
         Transformer transformer = TransformerFactory.newInstance().newTransformer();
         transformer.setOutputProperty("encoding", sprjyk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007lr\u001dq\u001c"));
         ByteArrayOutputStream a = new ByteArrayOutputStream();
         transformer.transform(domsource, new StreamResult(a));
         return a.toString();
      } catch (TransformerException transformerexception) {
         transformerexception.printStackTrace();
         return null;
      }
   }
}
