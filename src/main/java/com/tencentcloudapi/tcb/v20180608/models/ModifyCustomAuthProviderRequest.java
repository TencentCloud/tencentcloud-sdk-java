/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyCustomAuthProviderRequest extends AbstractModel {

    /**
    * <p>环境id</p>
    */
    @SerializedName("EnvId")
    @Expose
    private String EnvId;

    /**
    * <p>Provider标识，oautha2或者oidc类型必须以custom:开头。最大 128 字符。SAML 创建时建议始终传 Identifier，如果不传，删除SAML类型只能拿 Id（UUID）去删，如果SAMLIdentifier这样响应有、回传可删，形成闭环。</p>
    */
    @SerializedName("Identifier")
    @Expose
    private String Identifier;

    /**
    * <p>展示名。最大 128 字符。</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>OAuth client id</p>
    */
    @SerializedName("ClientId")
    @Expose
    private String ClientId;

    /**
    * <p>OAuth client secret(明文；响应中永不出现)。最大 512 字符。</p>
    */
    @SerializedName("ClientSecret")
    @Expose
    private String ClientSecret;

    /**
    * <p>OIDC多audience。最多支持 100 个。</p>
    */
    @SerializedName("AcceptableClientIds")
    @Expose
    private String [] AcceptableClientIds;

    /**
    * <p>请求scope</p>
    */
    @SerializedName("Scopes")
    @Expose
    private String [] Scopes;

    /**
    * <p>PKCEEnabled</p>
    */
    @SerializedName("PKCEEnabled")
    @Expose
    private Boolean PKCEEnabled;

    /**
    * <p>用户属性映射规则。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;email&quot;:&quot;$.email&quot;}</p>
    */
    @SerializedName("AttributeMapping")
    @Expose
    private String AttributeMapping;

    /**
    * <p>把指定 claim 透传进 JWT 的 custom_claims，供 RLS 策略使用</p>
    */
    @SerializedName("CustomClaimsAllowList")
    @Expose
    private String [] CustomClaimsAllowList;

    /**
    * <p>额外授权查询参数。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;prompt&quot;:&quot;consent&quot;}</p>
    */
    @SerializedName("AuthorizationParams")
    @Expose
    private String AuthorizationParams;

    /**
    * <p>启停开关</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>允许不返回email</p>
    */
    @SerializedName("EmailOptional")
    @Expose
    private Boolean EmailOptional;

    /**
    * <p>OIDC Issuer(仅oidc)。最大 512 字符。</p>
    */
    @SerializedName("Issuer")
    @Expose
    private String Issuer;

    /**
    * <p>OIDC Discovery URL(仅oidc)。最大 1024 字符。</p>
    */
    @SerializedName("DiscoveryUrl")
    @Expose
    private String DiscoveryUrl;

    /**
    * <p>跳过nonce校验(仅oidc)</p>
    */
    @SerializedName("SkipNonceCheck")
    @Expose
    private Boolean SkipNonceCheck;

    /**
    * <p>授权端点(仅oauth2)。最大 1024 字符。</p>
    */
    @SerializedName("AuthorizationUrl")
    @Expose
    private String AuthorizationUrl;

    /**
    * <p>Token端点(仅oauth2)</p>
    */
    @SerializedName("TokenUrl")
    @Expose
    private String TokenUrl;

    /**
    * <p>查询用户信息端点</p>
    */
    @SerializedName("UserInfoUrl")
    @Expose
    private String UserInfoUrl;

    /**
    * <p>JWKS URI(仅oauth2)。最大 1024 字符。</p>
    */
    @SerializedName("JwksUri")
    @Expose
    private String JwksUri;

    /**
    * <p>IdP 在内网/无发布地址，管理员从 IdP 控制台导出 XML 粘贴</p>
    */
    @SerializedName("MetadataXml")
    @Expose
    private String MetadataXml;

    /**
    * <p>IdP 有公网可达的元数据发布地址（Okta、Entra ID、Keycloak 都有），证书轮换时无需人工更新</p>
    */
    @SerializedName("MetadataUrl")
    @Expose
    private String MetadataUrl;

    /**
    * <p>控制 SP 发起认证请求时 AuthnRequest.NameIDPolicy.Format 的值，即「要求 IdP 用什么形式标识用户」。影响登录后拿到的用户 ID 形态。</p><p>枚举值：</p><ul><li>不传： 用户ID以SP 元数据声明 persistent，大多数 IdP，可以获取到稳定不透明 ID（如 UUID）。</li><li>urn:oasis:names:tc:SAML:1.1:nameid-format:emailAddress： 用户 ID 即邮箱（会转小写，同时回填 email），IdP 用邮箱做主体，或你希望 SAML 用户与邮箱账户打通。</li><li>urn:oasis:names:tc:SAML:2.0:nameid-format:persistent： 显式要求持久 ID，某些 IdP 要求显式声明。</li><li>urn:oasis:names:tc:SAML:2.0:nameid-format:transient： 每次断言都变的临时 ID，基本别用：无法识别同一用户（代码注释明确说它不能用于标识用户）。</li><li>urn:oasis:names:tc:SAML:1.1:nameid-format:unspecified： SP不指定，由 IdP 决定，IdP 不接受任何 format 要求时的兜底。</li></ul>
    */
    @SerializedName("NameIdFormat")
    @Expose
    private String NameIdFormat;

    /**
    * <p>身份源类型，创建后不可改。最大 256 字符。</p><p>枚举值：</p><ul><li>oauth2： oauth2类型</li><li>oidc： oidc类型</li><li>saml： saml类型</li><li>cas： cas类型</li></ul>
    */
    @SerializedName("ProviderType")
    @Expose
    private String ProviderType;

    /**
    * <p>可选，CAS 专属，ProviderType=cas 时生效。CAS IdP serviceValidate 响应中用户名属性的取值键，即从认证成功报文里提取用户唯一标识的字段名。未配置时数据面按 “user”取值。支持点路径下钻嵌套结构，如 attributes.uid</p><p>默认值：user</p>
    */
    @SerializedName("NameAttribute")
    @Expose
    private String NameAttribute;

    /**
     * Get <p>环境id</p> 
     * @return EnvId <p>环境id</p>
     */
    public String getEnvId() {
        return this.EnvId;
    }

    /**
     * Set <p>环境id</p>
     * @param EnvId <p>环境id</p>
     */
    public void setEnvId(String EnvId) {
        this.EnvId = EnvId;
    }

    /**
     * Get <p>Provider标识，oautha2或者oidc类型必须以custom:开头。最大 128 字符。SAML 创建时建议始终传 Identifier，如果不传，删除SAML类型只能拿 Id（UUID）去删，如果SAMLIdentifier这样响应有、回传可删，形成闭环。</p> 
     * @return Identifier <p>Provider标识，oautha2或者oidc类型必须以custom:开头。最大 128 字符。SAML 创建时建议始终传 Identifier，如果不传，删除SAML类型只能拿 Id（UUID）去删，如果SAMLIdentifier这样响应有、回传可删，形成闭环。</p>
     */
    public String getIdentifier() {
        return this.Identifier;
    }

    /**
     * Set <p>Provider标识，oautha2或者oidc类型必须以custom:开头。最大 128 字符。SAML 创建时建议始终传 Identifier，如果不传，删除SAML类型只能拿 Id（UUID）去删，如果SAMLIdentifier这样响应有、回传可删，形成闭环。</p>
     * @param Identifier <p>Provider标识，oautha2或者oidc类型必须以custom:开头。最大 128 字符。SAML 创建时建议始终传 Identifier，如果不传，删除SAML类型只能拿 Id（UUID）去删，如果SAMLIdentifier这样响应有、回传可删，形成闭环。</p>
     */
    public void setIdentifier(String Identifier) {
        this.Identifier = Identifier;
    }

    /**
     * Get <p>展示名。最大 128 字符。</p> 
     * @return Name <p>展示名。最大 128 字符。</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>展示名。最大 128 字符。</p>
     * @param Name <p>展示名。最大 128 字符。</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>OAuth client id</p> 
     * @return ClientId <p>OAuth client id</p>
     */
    public String getClientId() {
        return this.ClientId;
    }

    /**
     * Set <p>OAuth client id</p>
     * @param ClientId <p>OAuth client id</p>
     */
    public void setClientId(String ClientId) {
        this.ClientId = ClientId;
    }

    /**
     * Get <p>OAuth client secret(明文；响应中永不出现)。最大 512 字符。</p> 
     * @return ClientSecret <p>OAuth client secret(明文；响应中永不出现)。最大 512 字符。</p>
     */
    public String getClientSecret() {
        return this.ClientSecret;
    }

    /**
     * Set <p>OAuth client secret(明文；响应中永不出现)。最大 512 字符。</p>
     * @param ClientSecret <p>OAuth client secret(明文；响应中永不出现)。最大 512 字符。</p>
     */
    public void setClientSecret(String ClientSecret) {
        this.ClientSecret = ClientSecret;
    }

    /**
     * Get <p>OIDC多audience。最多支持 100 个。</p> 
     * @return AcceptableClientIds <p>OIDC多audience。最多支持 100 个。</p>
     */
    public String [] getAcceptableClientIds() {
        return this.AcceptableClientIds;
    }

    /**
     * Set <p>OIDC多audience。最多支持 100 个。</p>
     * @param AcceptableClientIds <p>OIDC多audience。最多支持 100 个。</p>
     */
    public void setAcceptableClientIds(String [] AcceptableClientIds) {
        this.AcceptableClientIds = AcceptableClientIds;
    }

    /**
     * Get <p>请求scope</p> 
     * @return Scopes <p>请求scope</p>
     */
    public String [] getScopes() {
        return this.Scopes;
    }

    /**
     * Set <p>请求scope</p>
     * @param Scopes <p>请求scope</p>
     */
    public void setScopes(String [] Scopes) {
        this.Scopes = Scopes;
    }

    /**
     * Get <p>PKCEEnabled</p> 
     * @return PKCEEnabled <p>PKCEEnabled</p>
     */
    public Boolean getPKCEEnabled() {
        return this.PKCEEnabled;
    }

    /**
     * Set <p>PKCEEnabled</p>
     * @param PKCEEnabled <p>PKCEEnabled</p>
     */
    public void setPKCEEnabled(Boolean PKCEEnabled) {
        this.PKCEEnabled = PKCEEnabled;
    }

    /**
     * Get <p>用户属性映射规则。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;email&quot;:&quot;$.email&quot;}</p> 
     * @return AttributeMapping <p>用户属性映射规则。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;email&quot;:&quot;$.email&quot;}</p>
     */
    public String getAttributeMapping() {
        return this.AttributeMapping;
    }

    /**
     * Set <p>用户属性映射规则。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;email&quot;:&quot;$.email&quot;}</p>
     * @param AttributeMapping <p>用户属性映射规则。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;email&quot;:&quot;$.email&quot;}</p>
     */
    public void setAttributeMapping(String AttributeMapping) {
        this.AttributeMapping = AttributeMapping;
    }

    /**
     * Get <p>把指定 claim 透传进 JWT 的 custom_claims，供 RLS 策略使用</p> 
     * @return CustomClaimsAllowList <p>把指定 claim 透传进 JWT 的 custom_claims，供 RLS 策略使用</p>
     */
    public String [] getCustomClaimsAllowList() {
        return this.CustomClaimsAllowList;
    }

    /**
     * Set <p>把指定 claim 透传进 JWT 的 custom_claims，供 RLS 策略使用</p>
     * @param CustomClaimsAllowList <p>把指定 claim 透传进 JWT 的 custom_claims，供 RLS 策略使用</p>
     */
    public void setCustomClaimsAllowList(String [] CustomClaimsAllowList) {
        this.CustomClaimsAllowList = CustomClaimsAllowList;
    }

    /**
     * Get <p>额外授权查询参数。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;prompt&quot;:&quot;consent&quot;}</p> 
     * @return AuthorizationParams <p>额外授权查询参数。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;prompt&quot;:&quot;consent&quot;}</p>
     */
    public String getAuthorizationParams() {
        return this.AuthorizationParams;
    }

    /**
     * Set <p>额外授权查询参数。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;prompt&quot;:&quot;consent&quot;}</p>
     * @param AuthorizationParams <p>额外授权查询参数。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;prompt&quot;:&quot;consent&quot;}</p>
     */
    public void setAuthorizationParams(String AuthorizationParams) {
        this.AuthorizationParams = AuthorizationParams;
    }

    /**
     * Get <p>启停开关</p> 
     * @return Enabled <p>启停开关</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>启停开关</p>
     * @param Enabled <p>启停开关</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>允许不返回email</p> 
     * @return EmailOptional <p>允许不返回email</p>
     */
    public Boolean getEmailOptional() {
        return this.EmailOptional;
    }

    /**
     * Set <p>允许不返回email</p>
     * @param EmailOptional <p>允许不返回email</p>
     */
    public void setEmailOptional(Boolean EmailOptional) {
        this.EmailOptional = EmailOptional;
    }

    /**
     * Get <p>OIDC Issuer(仅oidc)。最大 512 字符。</p> 
     * @return Issuer <p>OIDC Issuer(仅oidc)。最大 512 字符。</p>
     */
    public String getIssuer() {
        return this.Issuer;
    }

    /**
     * Set <p>OIDC Issuer(仅oidc)。最大 512 字符。</p>
     * @param Issuer <p>OIDC Issuer(仅oidc)。最大 512 字符。</p>
     */
    public void setIssuer(String Issuer) {
        this.Issuer = Issuer;
    }

    /**
     * Get <p>OIDC Discovery URL(仅oidc)。最大 1024 字符。</p> 
     * @return DiscoveryUrl <p>OIDC Discovery URL(仅oidc)。最大 1024 字符。</p>
     */
    public String getDiscoveryUrl() {
        return this.DiscoveryUrl;
    }

    /**
     * Set <p>OIDC Discovery URL(仅oidc)。最大 1024 字符。</p>
     * @param DiscoveryUrl <p>OIDC Discovery URL(仅oidc)。最大 1024 字符。</p>
     */
    public void setDiscoveryUrl(String DiscoveryUrl) {
        this.DiscoveryUrl = DiscoveryUrl;
    }

    /**
     * Get <p>跳过nonce校验(仅oidc)</p> 
     * @return SkipNonceCheck <p>跳过nonce校验(仅oidc)</p>
     */
    public Boolean getSkipNonceCheck() {
        return this.SkipNonceCheck;
    }

    /**
     * Set <p>跳过nonce校验(仅oidc)</p>
     * @param SkipNonceCheck <p>跳过nonce校验(仅oidc)</p>
     */
    public void setSkipNonceCheck(Boolean SkipNonceCheck) {
        this.SkipNonceCheck = SkipNonceCheck;
    }

    /**
     * Get <p>授权端点(仅oauth2)。最大 1024 字符。</p> 
     * @return AuthorizationUrl <p>授权端点(仅oauth2)。最大 1024 字符。</p>
     */
    public String getAuthorizationUrl() {
        return this.AuthorizationUrl;
    }

    /**
     * Set <p>授权端点(仅oauth2)。最大 1024 字符。</p>
     * @param AuthorizationUrl <p>授权端点(仅oauth2)。最大 1024 字符。</p>
     */
    public void setAuthorizationUrl(String AuthorizationUrl) {
        this.AuthorizationUrl = AuthorizationUrl;
    }

    /**
     * Get <p>Token端点(仅oauth2)</p> 
     * @return TokenUrl <p>Token端点(仅oauth2)</p>
     */
    public String getTokenUrl() {
        return this.TokenUrl;
    }

    /**
     * Set <p>Token端点(仅oauth2)</p>
     * @param TokenUrl <p>Token端点(仅oauth2)</p>
     */
    public void setTokenUrl(String TokenUrl) {
        this.TokenUrl = TokenUrl;
    }

    /**
     * Get <p>查询用户信息端点</p> 
     * @return UserInfoUrl <p>查询用户信息端点</p>
     */
    public String getUserInfoUrl() {
        return this.UserInfoUrl;
    }

    /**
     * Set <p>查询用户信息端点</p>
     * @param UserInfoUrl <p>查询用户信息端点</p>
     */
    public void setUserInfoUrl(String UserInfoUrl) {
        this.UserInfoUrl = UserInfoUrl;
    }

    /**
     * Get <p>JWKS URI(仅oauth2)。最大 1024 字符。</p> 
     * @return JwksUri <p>JWKS URI(仅oauth2)。最大 1024 字符。</p>
     */
    public String getJwksUri() {
        return this.JwksUri;
    }

    /**
     * Set <p>JWKS URI(仅oauth2)。最大 1024 字符。</p>
     * @param JwksUri <p>JWKS URI(仅oauth2)。最大 1024 字符。</p>
     */
    public void setJwksUri(String JwksUri) {
        this.JwksUri = JwksUri;
    }

    /**
     * Get <p>IdP 在内网/无发布地址，管理员从 IdP 控制台导出 XML 粘贴</p> 
     * @return MetadataXml <p>IdP 在内网/无发布地址，管理员从 IdP 控制台导出 XML 粘贴</p>
     */
    public String getMetadataXml() {
        return this.MetadataXml;
    }

    /**
     * Set <p>IdP 在内网/无发布地址，管理员从 IdP 控制台导出 XML 粘贴</p>
     * @param MetadataXml <p>IdP 在内网/无发布地址，管理员从 IdP 控制台导出 XML 粘贴</p>
     */
    public void setMetadataXml(String MetadataXml) {
        this.MetadataXml = MetadataXml;
    }

    /**
     * Get <p>IdP 有公网可达的元数据发布地址（Okta、Entra ID、Keycloak 都有），证书轮换时无需人工更新</p> 
     * @return MetadataUrl <p>IdP 有公网可达的元数据发布地址（Okta、Entra ID、Keycloak 都有），证书轮换时无需人工更新</p>
     */
    public String getMetadataUrl() {
        return this.MetadataUrl;
    }

    /**
     * Set <p>IdP 有公网可达的元数据发布地址（Okta、Entra ID、Keycloak 都有），证书轮换时无需人工更新</p>
     * @param MetadataUrl <p>IdP 有公网可达的元数据发布地址（Okta、Entra ID、Keycloak 都有），证书轮换时无需人工更新</p>
     */
    public void setMetadataUrl(String MetadataUrl) {
        this.MetadataUrl = MetadataUrl;
    }

    /**
     * Get <p>控制 SP 发起认证请求时 AuthnRequest.NameIDPolicy.Format 的值，即「要求 IdP 用什么形式标识用户」。影响登录后拿到的用户 ID 形态。</p><p>枚举值：</p><ul><li>不传： 用户ID以SP 元数据声明 persistent，大多数 IdP，可以获取到稳定不透明 ID（如 UUID）。</li><li>urn:oasis:names:tc:SAML:1.1:nameid-format:emailAddress： 用户 ID 即邮箱（会转小写，同时回填 email），IdP 用邮箱做主体，或你希望 SAML 用户与邮箱账户打通。</li><li>urn:oasis:names:tc:SAML:2.0:nameid-format:persistent： 显式要求持久 ID，某些 IdP 要求显式声明。</li><li>urn:oasis:names:tc:SAML:2.0:nameid-format:transient： 每次断言都变的临时 ID，基本别用：无法识别同一用户（代码注释明确说它不能用于标识用户）。</li><li>urn:oasis:names:tc:SAML:1.1:nameid-format:unspecified： SP不指定，由 IdP 决定，IdP 不接受任何 format 要求时的兜底。</li></ul> 
     * @return NameIdFormat <p>控制 SP 发起认证请求时 AuthnRequest.NameIDPolicy.Format 的值，即「要求 IdP 用什么形式标识用户」。影响登录后拿到的用户 ID 形态。</p><p>枚举值：</p><ul><li>不传： 用户ID以SP 元数据声明 persistent，大多数 IdP，可以获取到稳定不透明 ID（如 UUID）。</li><li>urn:oasis:names:tc:SAML:1.1:nameid-format:emailAddress： 用户 ID 即邮箱（会转小写，同时回填 email），IdP 用邮箱做主体，或你希望 SAML 用户与邮箱账户打通。</li><li>urn:oasis:names:tc:SAML:2.0:nameid-format:persistent： 显式要求持久 ID，某些 IdP 要求显式声明。</li><li>urn:oasis:names:tc:SAML:2.0:nameid-format:transient： 每次断言都变的临时 ID，基本别用：无法识别同一用户（代码注释明确说它不能用于标识用户）。</li><li>urn:oasis:names:tc:SAML:1.1:nameid-format:unspecified： SP不指定，由 IdP 决定，IdP 不接受任何 format 要求时的兜底。</li></ul>
     */
    public String getNameIdFormat() {
        return this.NameIdFormat;
    }

    /**
     * Set <p>控制 SP 发起认证请求时 AuthnRequest.NameIDPolicy.Format 的值，即「要求 IdP 用什么形式标识用户」。影响登录后拿到的用户 ID 形态。</p><p>枚举值：</p><ul><li>不传： 用户ID以SP 元数据声明 persistent，大多数 IdP，可以获取到稳定不透明 ID（如 UUID）。</li><li>urn:oasis:names:tc:SAML:1.1:nameid-format:emailAddress： 用户 ID 即邮箱（会转小写，同时回填 email），IdP 用邮箱做主体，或你希望 SAML 用户与邮箱账户打通。</li><li>urn:oasis:names:tc:SAML:2.0:nameid-format:persistent： 显式要求持久 ID，某些 IdP 要求显式声明。</li><li>urn:oasis:names:tc:SAML:2.0:nameid-format:transient： 每次断言都变的临时 ID，基本别用：无法识别同一用户（代码注释明确说它不能用于标识用户）。</li><li>urn:oasis:names:tc:SAML:1.1:nameid-format:unspecified： SP不指定，由 IdP 决定，IdP 不接受任何 format 要求时的兜底。</li></ul>
     * @param NameIdFormat <p>控制 SP 发起认证请求时 AuthnRequest.NameIDPolicy.Format 的值，即「要求 IdP 用什么形式标识用户」。影响登录后拿到的用户 ID 形态。</p><p>枚举值：</p><ul><li>不传： 用户ID以SP 元数据声明 persistent，大多数 IdP，可以获取到稳定不透明 ID（如 UUID）。</li><li>urn:oasis:names:tc:SAML:1.1:nameid-format:emailAddress： 用户 ID 即邮箱（会转小写，同时回填 email），IdP 用邮箱做主体，或你希望 SAML 用户与邮箱账户打通。</li><li>urn:oasis:names:tc:SAML:2.0:nameid-format:persistent： 显式要求持久 ID，某些 IdP 要求显式声明。</li><li>urn:oasis:names:tc:SAML:2.0:nameid-format:transient： 每次断言都变的临时 ID，基本别用：无法识别同一用户（代码注释明确说它不能用于标识用户）。</li><li>urn:oasis:names:tc:SAML:1.1:nameid-format:unspecified： SP不指定，由 IdP 决定，IdP 不接受任何 format 要求时的兜底。</li></ul>
     */
    public void setNameIdFormat(String NameIdFormat) {
        this.NameIdFormat = NameIdFormat;
    }

    /**
     * Get <p>身份源类型，创建后不可改。最大 256 字符。</p><p>枚举值：</p><ul><li>oauth2： oauth2类型</li><li>oidc： oidc类型</li><li>saml： saml类型</li><li>cas： cas类型</li></ul> 
     * @return ProviderType <p>身份源类型，创建后不可改。最大 256 字符。</p><p>枚举值：</p><ul><li>oauth2： oauth2类型</li><li>oidc： oidc类型</li><li>saml： saml类型</li><li>cas： cas类型</li></ul>
     */
    public String getProviderType() {
        return this.ProviderType;
    }

    /**
     * Set <p>身份源类型，创建后不可改。最大 256 字符。</p><p>枚举值：</p><ul><li>oauth2： oauth2类型</li><li>oidc： oidc类型</li><li>saml： saml类型</li><li>cas： cas类型</li></ul>
     * @param ProviderType <p>身份源类型，创建后不可改。最大 256 字符。</p><p>枚举值：</p><ul><li>oauth2： oauth2类型</li><li>oidc： oidc类型</li><li>saml： saml类型</li><li>cas： cas类型</li></ul>
     */
    public void setProviderType(String ProviderType) {
        this.ProviderType = ProviderType;
    }

    /**
     * Get <p>可选，CAS 专属，ProviderType=cas 时生效。CAS IdP serviceValidate 响应中用户名属性的取值键，即从认证成功报文里提取用户唯一标识的字段名。未配置时数据面按 “user”取值。支持点路径下钻嵌套结构，如 attributes.uid</p><p>默认值：user</p> 
     * @return NameAttribute <p>可选，CAS 专属，ProviderType=cas 时生效。CAS IdP serviceValidate 响应中用户名属性的取值键，即从认证成功报文里提取用户唯一标识的字段名。未配置时数据面按 “user”取值。支持点路径下钻嵌套结构，如 attributes.uid</p><p>默认值：user</p>
     */
    public String getNameAttribute() {
        return this.NameAttribute;
    }

    /**
     * Set <p>可选，CAS 专属，ProviderType=cas 时生效。CAS IdP serviceValidate 响应中用户名属性的取值键，即从认证成功报文里提取用户唯一标识的字段名。未配置时数据面按 “user”取值。支持点路径下钻嵌套结构，如 attributes.uid</p><p>默认值：user</p>
     * @param NameAttribute <p>可选，CAS 专属，ProviderType=cas 时生效。CAS IdP serviceValidate 响应中用户名属性的取值键，即从认证成功报文里提取用户唯一标识的字段名。未配置时数据面按 “user”取值。支持点路径下钻嵌套结构，如 attributes.uid</p><p>默认值：user</p>
     */
    public void setNameAttribute(String NameAttribute) {
        this.NameAttribute = NameAttribute;
    }

    public ModifyCustomAuthProviderRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyCustomAuthProviderRequest(ModifyCustomAuthProviderRequest source) {
        if (source.EnvId != null) {
            this.EnvId = new String(source.EnvId);
        }
        if (source.Identifier != null) {
            this.Identifier = new String(source.Identifier);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ClientId != null) {
            this.ClientId = new String(source.ClientId);
        }
        if (source.ClientSecret != null) {
            this.ClientSecret = new String(source.ClientSecret);
        }
        if (source.AcceptableClientIds != null) {
            this.AcceptableClientIds = new String[source.AcceptableClientIds.length];
            for (int i = 0; i < source.AcceptableClientIds.length; i++) {
                this.AcceptableClientIds[i] = new String(source.AcceptableClientIds[i]);
            }
        }
        if (source.Scopes != null) {
            this.Scopes = new String[source.Scopes.length];
            for (int i = 0; i < source.Scopes.length; i++) {
                this.Scopes[i] = new String(source.Scopes[i]);
            }
        }
        if (source.PKCEEnabled != null) {
            this.PKCEEnabled = new Boolean(source.PKCEEnabled);
        }
        if (source.AttributeMapping != null) {
            this.AttributeMapping = new String(source.AttributeMapping);
        }
        if (source.CustomClaimsAllowList != null) {
            this.CustomClaimsAllowList = new String[source.CustomClaimsAllowList.length];
            for (int i = 0; i < source.CustomClaimsAllowList.length; i++) {
                this.CustomClaimsAllowList[i] = new String(source.CustomClaimsAllowList[i]);
            }
        }
        if (source.AuthorizationParams != null) {
            this.AuthorizationParams = new String(source.AuthorizationParams);
        }
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.EmailOptional != null) {
            this.EmailOptional = new Boolean(source.EmailOptional);
        }
        if (source.Issuer != null) {
            this.Issuer = new String(source.Issuer);
        }
        if (source.DiscoveryUrl != null) {
            this.DiscoveryUrl = new String(source.DiscoveryUrl);
        }
        if (source.SkipNonceCheck != null) {
            this.SkipNonceCheck = new Boolean(source.SkipNonceCheck);
        }
        if (source.AuthorizationUrl != null) {
            this.AuthorizationUrl = new String(source.AuthorizationUrl);
        }
        if (source.TokenUrl != null) {
            this.TokenUrl = new String(source.TokenUrl);
        }
        if (source.UserInfoUrl != null) {
            this.UserInfoUrl = new String(source.UserInfoUrl);
        }
        if (source.JwksUri != null) {
            this.JwksUri = new String(source.JwksUri);
        }
        if (source.MetadataXml != null) {
            this.MetadataXml = new String(source.MetadataXml);
        }
        if (source.MetadataUrl != null) {
            this.MetadataUrl = new String(source.MetadataUrl);
        }
        if (source.NameIdFormat != null) {
            this.NameIdFormat = new String(source.NameIdFormat);
        }
        if (source.ProviderType != null) {
            this.ProviderType = new String(source.ProviderType);
        }
        if (source.NameAttribute != null) {
            this.NameAttribute = new String(source.NameAttribute);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EnvId", this.EnvId);
        this.setParamSimple(map, prefix + "Identifier", this.Identifier);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "ClientId", this.ClientId);
        this.setParamSimple(map, prefix + "ClientSecret", this.ClientSecret);
        this.setParamArraySimple(map, prefix + "AcceptableClientIds.", this.AcceptableClientIds);
        this.setParamArraySimple(map, prefix + "Scopes.", this.Scopes);
        this.setParamSimple(map, prefix + "PKCEEnabled", this.PKCEEnabled);
        this.setParamSimple(map, prefix + "AttributeMapping", this.AttributeMapping);
        this.setParamArraySimple(map, prefix + "CustomClaimsAllowList.", this.CustomClaimsAllowList);
        this.setParamSimple(map, prefix + "AuthorizationParams", this.AuthorizationParams);
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "EmailOptional", this.EmailOptional);
        this.setParamSimple(map, prefix + "Issuer", this.Issuer);
        this.setParamSimple(map, prefix + "DiscoveryUrl", this.DiscoveryUrl);
        this.setParamSimple(map, prefix + "SkipNonceCheck", this.SkipNonceCheck);
        this.setParamSimple(map, prefix + "AuthorizationUrl", this.AuthorizationUrl);
        this.setParamSimple(map, prefix + "TokenUrl", this.TokenUrl);
        this.setParamSimple(map, prefix + "UserInfoUrl", this.UserInfoUrl);
        this.setParamSimple(map, prefix + "JwksUri", this.JwksUri);
        this.setParamSimple(map, prefix + "MetadataXml", this.MetadataXml);
        this.setParamSimple(map, prefix + "MetadataUrl", this.MetadataUrl);
        this.setParamSimple(map, prefix + "NameIdFormat", this.NameIdFormat);
        this.setParamSimple(map, prefix + "ProviderType", this.ProviderType);
        this.setParamSimple(map, prefix + "NameAttribute", this.NameAttribute);

    }
}

