//package com.tbs.security;
//
//import io.jsonwebtoken.security.Keys;
//import io.jsonwebtoken.SignatureAlgorithm;
//
//
//// to get the jwt secret 
//public class SecretGenerator {
//
//    public static void main(String[] args) {
//        String secret = java.util.Base64.getEncoder()
//                .encodeToString(Keys.secretKeyFor(SignatureAlgorithm.HS256).getEncoded());
//
//        System.out.println(secret);
//    }
//}
