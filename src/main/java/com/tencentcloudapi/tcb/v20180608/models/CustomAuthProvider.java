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

public class CustomAuthProvider extends AbstractModel {

    /**
    * <p>Provider主键(UUID)</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>Provider标识(以custom:开头)</p>
    */
    @SerializedName("Identifier")
    @Expose
    private String Identifier;

    /**
    * <p>身份源类型，创建后不可改。最大 256 字符。</p><p>枚举值：</p><ul><li>oauth2： oauth2类型</li><li>oidc： oidc类型</li><li>saml： saml类型</li><li>cas： cas类型</li></ul>
    */
    @SerializedName("ProviderType")
    @Expose
    private String ProviderType;

    /**
    * <p>展示名</p>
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
    * <p>用户属性映射规则。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;email&quot;:&quot;$.email&quot;}</p>
    */
    @SerializedName("AttributeMapping")
    @Expose
    private String AttributeMapping;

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
    * <p>OIDC Issuer(仅oidc)</p>
    */
    @SerializedName("Issuer")
    @Expose
    private String Issuer;

    /**
    * <p>OIDC Discovery URL(仅oidc)</p>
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
    * <p>授权端点(仅oauth2)</p>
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
    * <p>查询用户端点</p>
    */
    @SerializedName("UserInfoUrl")
    @Expose
    private String UserInfoUrl;

    /**
    * <p>JWKS URI(仅oauth2)</p>
    */
    @SerializedName("JwksUri")
    @Expose
    private String JwksUri;

    /**
    * <p>创建时间(RFC3339)(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
    */
    @SerializedName("CreatedAt")
    @Expose
    private String CreatedAt;

    /**
    * <p>更新时间(RFC3339)(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
    */
    @SerializedName("UpdatedAt")
    @Expose
    private String UpdatedAt;

    /**
    * <p>SAML 协议的专属配置对象，即该身份源对接的 IdP 元数据与断言解析规则。仅当身份源类型为 SAML（ProviderType=saml）时返回；OAuth/OIDC、CAS 身份源的响应中不含该字段</p>
    */
    @SerializedName("Saml")
    @Expose
    private CustomSamlProvider Saml;

    /**
    * <p>可选，CAS 专属，ProviderType=cas 时生效。<br>CAS IdP serviceValidate 响应中用户名属性的取值键，即从认证成功报文里提取用户唯一标识的字段名。未配置时数据面按 “user”取值。支持点路径下钻嵌套结构，如 attributes.uid</p><p>默认值：user</p>
    */
    @SerializedName("NameAttribute")
    @Expose
    private String NameAttribute;

    /**
     * Get <p>Provider主键(UUID)</p> 
     * @return Id <p>Provider主键(UUID)</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>Provider主键(UUID)</p>
     * @param Id <p>Provider主键(UUID)</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>Provider标识(以custom:开头)</p> 
     * @return Identifier <p>Provider标识(以custom:开头)</p>
     */
    public String getIdentifier() {
        return this.Identifier;
    }

    /**
     * Set <p>Provider标识(以custom:开头)</p>
     * @param Identifier <p>Provider标识(以custom:开头)</p>
     */
    public void setIdentifier(String Identifier) {
        this.Identifier = Identifier;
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
     * Get <p>展示名</p> 
     * @return Name <p>展示名</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>展示名</p>
     * @param Name <p>展示名</p>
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
     * Get <p>OIDC Issuer(仅oidc)</p> 
     * @return Issuer <p>OIDC Issuer(仅oidc)</p>
     */
    public String getIssuer() {
        return this.Issuer;
    }

    /**
     * Set <p>OIDC Issuer(仅oidc)</p>
     * @param Issuer <p>OIDC Issuer(仅oidc)</p>
     */
    public void setIssuer(String Issuer) {
        this.Issuer = Issuer;
    }

    /**
     * Get <p>OIDC Discovery URL(仅oidc)</p> 
     * @return DiscoveryUrl <p>OIDC Discovery URL(仅oidc)</p>
     */
    public String getDiscoveryUrl() {
        return this.DiscoveryUrl;
    }

    /**
     * Set <p>OIDC Discovery URL(仅oidc)</p>
     * @param DiscoveryUrl <p>OIDC Discovery URL(仅oidc)</p>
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
     * Get <p>授权端点(仅oauth2)</p> 
     * @return AuthorizationUrl <p>授权端点(仅oauth2)</p>
     */
    public String getAuthorizationUrl() {
        return this.AuthorizationUrl;
    }

    /**
     * Set <p>授权端点(仅oauth2)</p>
     * @param AuthorizationUrl <p>授权端点(仅oauth2)</p>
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
     * Get <p>查询用户端点</p> 
     * @return UserInfoUrl <p>查询用户端点</p>
     */
    public String getUserInfoUrl() {
        return this.UserInfoUrl;
    }

    /**
     * Set <p>查询用户端点</p>
     * @param UserInfoUrl <p>查询用户端点</p>
     */
    public void setUserInfoUrl(String UserInfoUrl) {
        this.UserInfoUrl = UserInfoUrl;
    }

    /**
     * Get <p>JWKS URI(仅oauth2)</p> 
     * @return JwksUri <p>JWKS URI(仅oauth2)</p>
     */
    public String getJwksUri() {
        return this.JwksUri;
    }

    /**
     * Set <p>JWKS URI(仅oauth2)</p>
     * @param JwksUri <p>JWKS URI(仅oauth2)</p>
     */
    public void setJwksUri(String JwksUri) {
        this.JwksUri = JwksUri;
    }

    /**
     * Get <p>创建时间(RFC3339)(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p> 
     * @return CreatedAt <p>创建时间(RFC3339)(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public String getCreatedAt() {
        return this.CreatedAt;
    }

    /**
     * Set <p>创建时间(RFC3339)(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     * @param CreatedAt <p>创建时间(RFC3339)(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public void setCreatedAt(String CreatedAt) {
        this.CreatedAt = CreatedAt;
    }

    /**
     * Get <p>更新时间(RFC3339)(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p> 
     * @return UpdatedAt <p>更新时间(RFC3339)(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public String getUpdatedAt() {
        return this.UpdatedAt;
    }

    /**
     * Set <p>更新时间(RFC3339)(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     * @param UpdatedAt <p>更新时间(RFC3339)(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public void setUpdatedAt(String UpdatedAt) {
        this.UpdatedAt = UpdatedAt;
    }

    /**
     * Get <p>SAML 协议的专属配置对象，即该身份源对接的 IdP 元数据与断言解析规则。仅当身份源类型为 SAML（ProviderType=saml）时返回；OAuth/OIDC、CAS 身份源的响应中不含该字段</p> 
     * @return Saml <p>SAML 协议的专属配置对象，即该身份源对接的 IdP 元数据与断言解析规则。仅当身份源类型为 SAML（ProviderType=saml）时返回；OAuth/OIDC、CAS 身份源的响应中不含该字段</p>
     */
    public CustomSamlProvider getSaml() {
        return this.Saml;
    }

    /**
     * Set <p>SAML 协议的专属配置对象，即该身份源对接的 IdP 元数据与断言解析规则。仅当身份源类型为 SAML（ProviderType=saml）时返回；OAuth/OIDC、CAS 身份源的响应中不含该字段</p>
     * @param Saml <p>SAML 协议的专属配置对象，即该身份源对接的 IdP 元数据与断言解析规则。仅当身份源类型为 SAML（ProviderType=saml）时返回；OAuth/OIDC、CAS 身份源的响应中不含该字段</p>
     */
    public void setSaml(CustomSamlProvider Saml) {
        this.Saml = Saml;
    }

    /**
     * Get <p>可选，CAS 专属，ProviderType=cas 时生效。<br>CAS IdP serviceValidate 响应中用户名属性的取值键，即从认证成功报文里提取用户唯一标识的字段名。未配置时数据面按 “user”取值。支持点路径下钻嵌套结构，如 attributes.uid</p><p>默认值：user</p> 
     * @return NameAttribute <p>可选，CAS 专属，ProviderType=cas 时生效。<br>CAS IdP serviceValidate 响应中用户名属性的取值键，即从认证成功报文里提取用户唯一标识的字段名。未配置时数据面按 “user”取值。支持点路径下钻嵌套结构，如 attributes.uid</p><p>默认值：user</p>
     */
    public String getNameAttribute() {
        return this.NameAttribute;
    }

    /**
     * Set <p>可选，CAS 专属，ProviderType=cas 时生效。<br>CAS IdP serviceValidate 响应中用户名属性的取值键，即从认证成功报文里提取用户唯一标识的字段名。未配置时数据面按 “user”取值。支持点路径下钻嵌套结构，如 attributes.uid</p><p>默认值：user</p>
     * @param NameAttribute <p>可选，CAS 专属，ProviderType=cas 时生效。<br>CAS IdP serviceValidate 响应中用户名属性的取值键，即从认证成功报文里提取用户唯一标识的字段名。未配置时数据面按 “user”取值。支持点路径下钻嵌套结构，如 attributes.uid</p><p>默认值：user</p>
     */
    public void setNameAttribute(String NameAttribute) {
        this.NameAttribute = NameAttribute;
    }

    public CustomAuthProvider() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomAuthProvider(CustomAuthProvider source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Identifier != null) {
            this.Identifier = new String(source.Identifier);
        }
        if (source.ProviderType != null) {
            this.ProviderType = new String(source.ProviderType);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ClientId != null) {
            this.ClientId = new String(source.ClientId);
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
        if (source.AttributeMapping != null) {
            this.AttributeMapping = new String(source.AttributeMapping);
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
        if (source.CreatedAt != null) {
            this.CreatedAt = new String(source.CreatedAt);
        }
        if (source.UpdatedAt != null) {
            this.UpdatedAt = new String(source.UpdatedAt);
        }
        if (source.Saml != null) {
            this.Saml = new CustomSamlProvider(source.Saml);
        }
        if (source.NameAttribute != null) {
            this.NameAttribute = new String(source.NameAttribute);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Identifier", this.Identifier);
        this.setParamSimple(map, prefix + "ProviderType", this.ProviderType);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "ClientId", this.ClientId);
        this.setParamArraySimple(map, prefix + "AcceptableClientIds.", this.AcceptableClientIds);
        this.setParamArraySimple(map, prefix + "Scopes.", this.Scopes);
        this.setParamSimple(map, prefix + "AttributeMapping", this.AttributeMapping);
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
        this.setParamSimple(map, prefix + "CreatedAt", this.CreatedAt);
        this.setParamSimple(map, prefix + "UpdatedAt", this.UpdatedAt);
        this.setParamObj(map, prefix + "Saml.", this.Saml);
        this.setParamSimple(map, prefix + "NameAttribute", this.NameAttribute);

    }
}

