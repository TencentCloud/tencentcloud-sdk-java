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

public class AuthConfig extends AbstractModel {

    /**
    * <p>启用自定义OAuth Provider</p>
    */
    @SerializedName("CustomOauthEnabled")
    @Expose
    private Boolean CustomOauthEnabled;

    /**
    * <p>关闭注册</p>
    */
    @SerializedName("DisableSignup")
    @Expose
    private Boolean DisableSignup;

    /**
    * <p>允许匿名用户</p>
    */
    @SerializedName("ExternalAnonymousUsersEnabled")
    @Expose
    private Boolean ExternalAnonymousUsersEnabled;

    /**
    * <p>Apple 附加client id。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Apple 的 Web 登录用 Services ID，iOS/macOS 原生「Sign in with Apple」用 App Bundle ID，两者 ID 不同，都需被接受。</p>
    */
    @SerializedName("ExternalAppleAdditionalClientIds")
    @Expose
    private String ExternalAppleAdditionalClientIds;

    /**
    * <p>apple OAuth client id</p>
    */
    @SerializedName("ExternalAppleClientId")
    @Expose
    private String ExternalAppleClientId;

    /**
    * <p>apple 启用开关</p>
    */
    @SerializedName("ExternalAppleEnabled")
    @Expose
    private Boolean ExternalAppleEnabled;

    /**
    * <p>apple OAuth client secret(敏感)</p>
    */
    @SerializedName("ExternalAppleSecret")
    @Expose
    private String ExternalAppleSecret;

    /**
    * <p>启用邮箱登录</p>
    */
    @SerializedName("ExternalEmailEnabled")
    @Expose
    private Boolean ExternalEmailEnabled;

    /**
    * <p>启用邮箱MagicLink</p>
    */
    @SerializedName("ExternalEmailMagicLinkEnabled")
    @Expose
    private Boolean ExternalEmailMagicLinkEnabled;

    /**
    * <p>github OAuth client id</p>
    */
    @SerializedName("ExternalGithubClientId")
    @Expose
    private String ExternalGithubClientId;

    /**
    * <p>github 启用开关</p>
    */
    @SerializedName("ExternalGithubEnabled")
    @Expose
    private Boolean ExternalGithubEnabled;

    /**
    * <p>github OAuth client secret(敏感)</p>
    */
    @SerializedName("ExternalGithubSecret")
    @Expose
    private String ExternalGithubSecret;

    /**
    * <p>启用手机号登录</p>
    */
    @SerializedName("ExternalPhoneEnabled")
    @Expose
    private Boolean ExternalPhoneEnabled;

    /**
    * <p>OAuth默认回调URL</p>
    */
    @SerializedName("ExternalRedirectUrl")
    @Expose
    private String ExternalRedirectUrl;

    /**
    * <p>JWT过期时间(秒)</p>
    */
    @SerializedName("JwtExp")
    @Expose
    private Long JwtExp;

    /**
    * <p>允许未验证邮箱登录</p>
    */
    @SerializedName("MailerAllowUnverifiedEmailSignIns")
    @Expose
    private Boolean MailerAllowUnverifiedEmailSignIns;

    /**
    * <p>免邮箱验证</p>
    */
    @SerializedName("MailerAUTOCONFIRM")
    @Expose
    private Boolean MailerAUTOCONFIRM;

    /**
    * <p>邮件OTP过期(秒)</p>
    */
    @SerializedName("MailerOtpExp")
    @Expose
    private Long MailerOtpExp;

    /**
    * <p>邮件OTP长度</p>
    */
    @SerializedName("MailerOtpLength")
    @Expose
    private Long MailerOtpLength;

    /**
    * <p>安全邮箱变更</p>
    */
    @SerializedName("MailerSecureEmailChangeEnabled")
    @Expose
    private Boolean MailerSecureEmailChangeEnabled;

    /**
    * <p>确认邮件主题</p>
    */
    @SerializedName("MailerSubjectsConfirmation")
    @Expose
    private String MailerSubjectsConfirmation;

    /**
    * <p>邮箱变更邮件主题</p>
    */
    @SerializedName("MailerSubjectsEmailChange")
    @Expose
    private String MailerSubjectsEmailChange;

    /**
    * <p>邀请邮件主题</p>
    */
    @SerializedName("MailerSubjectsInvite")
    @Expose
    private String MailerSubjectsInvite;

    /**
    * <p>魔法链接邮件主题</p>
    */
    @SerializedName("MailerSubjectsMagicLink")
    @Expose
    private String MailerSubjectsMagicLink;

    /**
    * <p>重认证邮件主题</p>
    */
    @SerializedName("MailerSubjectsREAUTHENTICATION")
    @Expose
    private String MailerSubjectsREAUTHENTICATION;

    /**
    * <p>密码恢复邮件主题</p>
    */
    @SerializedName("MailerSubjectsRecovery")
    @Expose
    private String MailerSubjectsRecovery;

    /**
    * <p>密码已变更通知邮件主题</p>
    */
    @SerializedName("MailerSubjectsPasswordChangedNotification")
    @Expose
    private String MailerSubjectsPasswordChangedNotification;

    /**
    * <p>邮箱已变更通知邮件主题</p>
    */
    @SerializedName("MailerSubjectsEmailChangedNotification")
    @Expose
    private String MailerSubjectsEmailChangedNotification;

    /**
    * <p>手机号已变更通知邮件主题</p>
    */
    @SerializedName("MailerSubjectsPhoneChangedNotification")
    @Expose
    private String MailerSubjectsPhoneChangedNotification;

    /**
    * <p>身份已绑定通知邮件主题</p>
    */
    @SerializedName("MailerSubjectsIdentityLinkedNotification")
    @Expose
    private String MailerSubjectsIdentityLinkedNotification;

    /**
    * <p>身份已解绑通知邮件主题</p>
    */
    @SerializedName("MailerSubjectsIdentityUnLinkedNotification")
    @Expose
    private String MailerSubjectsIdentityUnLinkedNotification;

    /**
    * <p>MFA因子已绑定通知邮件主题</p>
    */
    @SerializedName("MailerSubjectsMfaFactorEnrolledNotification")
    @Expose
    private String MailerSubjectsMfaFactorEnrolledNotification;

    /**
    * <p>MFA因子已解绑通知邮件主题</p>
    */
    @SerializedName("MailerSubjectsMfaFactorUnEnrolledNotification")
    @Expose
    private String MailerSubjectsMfaFactorUnEnrolledNotification;

    /**
    * <p>确认邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_CONFIRMATION_CONTENT;非空时直接作邮件正文)</p>
    */
    @SerializedName("MailerTemplatesConfirmationContent")
    @Expose
    private String MailerTemplatesConfirmationContent;

    /**
    * <p>邮箱变更邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_EMAIL_CHANGE_CONTENT;非空时直接作邮件正文)</p>
    */
    @SerializedName("MailerTemplatesEmailChangeContent")
    @Expose
    private String MailerTemplatesEmailChangeContent;

    /**
    * <p>邀请邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_INVITE_CONTENT;非空时直接作邮件正文)</p>
    */
    @SerializedName("MailerTemplatesInviteContent")
    @Expose
    private String MailerTemplatesInviteContent;

    /**
    * <p>魔法链接邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_MAGIC_LINK_CONTENT;非空时直接作邮件正文)</p>
    */
    @SerializedName("MailerTemplatesMagicLinkContent")
    @Expose
    private String MailerTemplatesMagicLinkContent;

    /**
    * <p>重认证邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_REAUTHENTICATION_CONTENT;非空时直接作邮件正文)</p>
    */
    @SerializedName("MailerTemplatesREAUTHENTICATIONContent")
    @Expose
    private String MailerTemplatesREAUTHENTICATIONContent;

    /**
    * <p>密码恢复邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_RECOVERY_CONTENT;非空时直接作邮件正文)</p>
    */
    @SerializedName("MailerTemplatesRecoveryContent")
    @Expose
    private String MailerTemplatesRecoveryContent;

    /**
    * <p>密码已变更通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_PASSWORD_CHANGED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
    */
    @SerializedName("MailerTemplatesPasswordChangedNotificationContent")
    @Expose
    private String MailerTemplatesPasswordChangedNotificationContent;

    /**
    * <p>邮箱已变更通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_EMAIL_CHANGED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
    */
    @SerializedName("MailerTemplatesEmailChangedNotificationContent")
    @Expose
    private String MailerTemplatesEmailChangedNotificationContent;

    /**
    * <p>手机号已变更通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_PHONE_CHANGED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
    */
    @SerializedName("MailerTemplatesPhoneChangedNotificationContent")
    @Expose
    private String MailerTemplatesPhoneChangedNotificationContent;

    /**
    * <p>身份已绑定通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_IDENTITY_LINKED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
    */
    @SerializedName("MailerTemplatesIdentityLinkedNotificationContent")
    @Expose
    private String MailerTemplatesIdentityLinkedNotificationContent;

    /**
    * <p>身份已解绑通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_IDENTITY_UNLINKED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
    */
    @SerializedName("MailerTemplatesIdentityUnLinkedNotificationContent")
    @Expose
    private String MailerTemplatesIdentityUnLinkedNotificationContent;

    /**
    * <p>MFA因子已绑定通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_MFA_FACTOR_ENROLLED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
    */
    @SerializedName("MailerTemplatesMfaFactorEnrolledNotificationContent")
    @Expose
    private String MailerTemplatesMfaFactorEnrolledNotificationContent;

    /**
    * <p>MFA因子已解绑通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_MFA_FACTOR_UNENROLLED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
    */
    @SerializedName("MailerTemplatesMfaFactorUnEnrolledNotificationContent")
    @Expose
    private String MailerTemplatesMfaFactorUnEnrolledNotificationContent;

    /**
    * <p>启用密码已变更通知邮件(对齐Supabase MAILER_NOTIFICATIONS_PASSWORD_CHANGED_ENABLED)</p>
    */
    @SerializedName("MailerNotificationsPasswordChangedEnabled")
    @Expose
    private Boolean MailerNotificationsPasswordChangedEnabled;

    /**
    * <p>启用邮箱已变更通知邮件(对齐Supabase MAILER_NOTIFICATIONS_EMAIL_CHANGED_ENABLED)</p>
    */
    @SerializedName("MailerNotificationsEmailChangedEnabled")
    @Expose
    private Boolean MailerNotificationsEmailChangedEnabled;

    /**
    * <p>启用手机号已变更通知邮件(对齐Supabase MAILER_NOTIFICATIONS_PHONE_CHANGED_ENABLED)</p>
    */
    @SerializedName("MailerNotificationsPhoneChangedEnabled")
    @Expose
    private Boolean MailerNotificationsPhoneChangedEnabled;

    /**
    * <p>启用身份已绑定通知邮件(对齐Supabase MAILER_NOTIFICATIONS_IDENTITY_LINKED_ENABLED)</p>
    */
    @SerializedName("MailerNotificationsIdentityLinkedEnabled")
    @Expose
    private Boolean MailerNotificationsIdentityLinkedEnabled;

    /**
    * <p>启用身份已解绑通知邮件(对齐Supabase MAILER_NOTIFICATIONS_IDENTITY_UNLINKED_ENABLED)</p>
    */
    @SerializedName("MailerNotificationsIdentityUnLinkedEnabled")
    @Expose
    private Boolean MailerNotificationsIdentityUnLinkedEnabled;

    /**
    * <p>启用MFA因子已绑定通知邮件(对齐Supabase MAILER_NOTIFICATIONS_MFA_FACTOR_ENROLLED_ENABLED)</p>
    */
    @SerializedName("MailerNotificationsMfaFactorEnrolledEnabled")
    @Expose
    private Boolean MailerNotificationsMfaFactorEnrolledEnabled;

    /**
    * <p>启用MFA因子已解绑通知邮件(对齐Supabase MAILER_NOTIFICATIONS_MFA_FACTOR_UNENROLLED_ENABLED)</p>
    */
    @SerializedName("MailerNotificationsMfaFactorUnEnrolledEnabled")
    @Expose
    private Boolean MailerNotificationsMfaFactorUnEnrolledEnabled;

    /**
    * <p>确认邮件回跳URL相对路径</p>
    */
    @SerializedName("MailerUrlPathsConfirmation")
    @Expose
    private String MailerUrlPathsConfirmation;

    /**
    * <p>邮箱变更邮件回跳URL相对路径</p>
    */
    @SerializedName("MailerUrlPathsEmailChange")
    @Expose
    private String MailerUrlPathsEmailChange;

    /**
    * <p>邀请邮件回跳URL相对路径</p>
    */
    @SerializedName("MailerUrlPathsInvite")
    @Expose
    private String MailerUrlPathsInvite;

    /**
    * <p>密码恢复邮件回跳URL相对路径</p>
    */
    @SerializedName("MailerUrlPathsRecovery")
    @Expose
    private String MailerUrlPathsRecovery;

    /**
    * <p>密码最短长度</p>
    */
    @SerializedName("PasswordMinLength")
    @Expose
    private Long PasswordMinLength;

    /**
    * <p>密码必需字符类别</p>
    */
    @SerializedName("PasswordRequiredCharacters")
    @Expose
    private String PasswordRequiredCharacters;

    /**
    * <p>匿名用户请求上限</p>
    */
    @SerializedName("RateLimitAnonymousUsers")
    @Expose
    private Long RateLimitAnonymousUsers;

    /**
    * <p>每小时发信上限</p>
    */
    @SerializedName("RateLimitEmailSent")
    @Expose
    private Long RateLimitEmailSent;

    /**
    * <p>每小时OTP上限</p>
    */
    @SerializedName("RateLimitOtp")
    @Expose
    private Long RateLimitOtp;

    /**
    * <p>每小时发短信上限</p>
    */
    @SerializedName("RateLimitSmsSent")
    @Expose
    private Long RateLimitSmsSent;

    /**
    * <p>5分钟token refresh上限</p>
    */
    @SerializedName("RateLimitTokenRefresh")
    @Expose
    private Long RateLimitTokenRefresh;

    /**
    * <p>5分钟verify上限</p>
    */
    @SerializedName("RateLimitVerify")
    @Expose
    private Long RateLimitVerify;

    /**
    * <p>允许加密断言</p>
    */
    @SerializedName("SamlAllowEncryptedAssertions")
    @Expose
    private Boolean SamlAllowEncryptedAssertions;

    /**
    * <p>启用SAML</p>
    */
    @SerializedName("SamlEnabled")
    @Expose
    private Boolean SamlEnabled;

    /**
    * <p>SAML对外URL</p>
    */
    @SerializedName("SamlExternalUrl")
    @Expose
    private String SamlExternalUrl;

    /**
    * <p>启用CAPTCHA</p>
    */
    @SerializedName("SecurityCaptchaEnabled")
    @Expose
    private Boolean SecurityCaptchaEnabled;

    /**
    * <p>CAPTCHA提供商(hcaptcha/turnstile)</p>
    */
    @SerializedName("SecurityCaptchaProvider")
    @Expose
    private String SecurityCaptchaProvider;

    /**
    * <p>CAPTCHA密钥(敏感)</p>
    */
    @SerializedName("SecurityCaptchaSecret")
    @Expose
    private String SecurityCaptchaSecret;

    /**
    * <p>允许手动绑定identity</p>
    */
    @SerializedName("SecurityManualLinkingEnabled")
    @Expose
    private Boolean SecurityManualLinkingEnabled;

    /**
    * <p>refresh token复用窗口(秒)</p>
    */
    @SerializedName("SecurityRefreshTokenReuseInterval")
    @Expose
    private Long SecurityRefreshTokenReuseInterval;

    /**
    * <p>SecurityUpdatePwdReAuth</p>
    */
    @SerializedName("SecurityUpdatePwdReAuth")
    @Expose
    private Boolean SecurityUpdatePwdReAuth;

    /**
    * <p>主站URL</p>
    */
    @SerializedName("SiteUrl")
    @Expose
    private String SiteUrl;

    /**
    * <p>是否免短信验证直接确认手机号</p>
    */
    @SerializedName("SmsAUTOCONFIRM")
    @Expose
    private Boolean SmsAUTOCONFIRM;

    /**
    * <p>同一手机号最短发信间隔(秒)</p>
    */
    @SerializedName("SmsMaxFrequency")
    @Expose
    private Long SmsMaxFrequency;

    /**
    * <p>短信OTP过期时间(秒)</p>
    */
    @SerializedName("SmsOtpExp")
    @Expose
    private Long SmsOtpExp;

    /**
    * <p>短信OTP长度</p>
    */
    @SerializedName("SmsOtpLength")
    @Expose
    private Long SmsOtpLength;

    /**
    * <p>短信服务商(twilio/messagebird/textlocal/vonage等)</p>
    */
    @SerializedName("SmsProvider")
    @Expose
    private String SmsProvider;

    /**
    * <p>测试用固定OTP(手机号:验证码,多个逗号分隔)</p>
    */
    @SerializedName("SmsTestOtp")
    @Expose
    private String SmsTestOtp;

    /**
    * <p>SMTP管理员邮箱</p>
    */
    @SerializedName("SmtpAdminEmail")
    @Expose
    private String SmtpAdminEmail;

    /**
    * <p>自定义SMTP头(JSON)</p>
    */
    @SerializedName("SmtpHeaders")
    @Expose
    private String SmtpHeaders;

    /**
    * <p>SMTP主机</p>
    */
    @SerializedName("SmtpHost")
    @Expose
    private String SmtpHost;

    /**
    * <p>SMTP日志</p>
    */
    @SerializedName("SmtpLoggingEnabled")
    @Expose
    private Boolean SmtpLoggingEnabled;

    /**
    * <p>最短发信间隔(秒)</p>
    */
    @SerializedName("SmtpMaxFrequency")
    @Expose
    private Long SmtpMaxFrequency;

    /**
    * <p>SMTP密码(敏感)</p>
    */
    @SerializedName("SmtpPass")
    @Expose
    private String SmtpPass;

    /**
    * <p>SMTP端口</p>
    */
    @SerializedName("SmtpPort")
    @Expose
    private Long SmtpPort;

    /**
    * <p>发件人名称</p>
    */
    @SerializedName("SmtpSenderName")
    @Expose
    private String SmtpSenderName;

    /**
    * <p>SMTP用户</p>
    */
    @SerializedName("SmtpUser")
    @Expose
    private String SmtpUser;

    /**
    * <p>重定向白名单(CSV)</p>
    */
    @SerializedName("UriAllowList")
    @Expose
    private String UriAllowList;

    /**
    * <p>更新时需要输入当前密码</p>
    */
    @SerializedName("SecurityUpdatePwdCurrentPwd")
    @Expose
    private Boolean SecurityUpdatePwdCurrentPwd;

    /**
    * <p>允许没有电子邮件地址的用户使用</p>
    */
    @SerializedName("ExternalAppleEmailOptional")
    @Expose
    private Boolean ExternalAppleEmailOptional;

    /**
    * <p>测试OTP有效期截止时间</p>
    */
    @SerializedName("SmsTestOtpValidUntil")
    @Expose
    private String SmsTestOtpValidUntil;

    /**
    * <p>BYO短信授权方式(secret_key=自填密钥,默认;assume_role=CAM策略授权,仅腾讯云,发送时按envID取STS临时凭证,无需托管密钥)</p>
    */
    @SerializedName("SmsBYOAuthType")
    @Expose
    private String SmsBYOAuthType;

    /**
    * <p>BYO短信 SecretId(阿里云为AccessKey ID;auth_type=secret_key时必填,明文存储可回显)</p>
    */
    @SerializedName("SmsBYOSecretId")
    @Expose
    private String SmsBYOSecretId;

    /**
    * <p>BYO短信 SecretKey(阿里云为AccessKey Secret;敏感,加密落库,回读掩码)</p>
    */
    @SerializedName("SmsBYOSecretKey")
    @Expose
    private String SmsBYOSecretKey;

    /**
    * <p>BYO短信凭据keyID(凭据管理服务托管密钥的引用,与自填密钥二选一)</p>
    */
    @SerializedName("SmsBYOCredentialKeyId")
    @Expose
    private String SmsBYOCredentialKeyId;

    /**
    * <p>腾讯云短信 SDK AppId(仅腾讯云;阿里云无需填写)</p>
    */
    @SerializedName("SmsBYOSdkAppId")
    @Expose
    private String SmsBYOSdkAppId;

    /**
    * <p>短信签名(腾讯云/阿里云通用)</p>
    */
    @SerializedName("SmsBYOSignName")
    @Expose
    private String SmsBYOSignName;

    /**
    * <p>短信模板ID(阿里云填模板CODE;模板变量固定为${code})</p>
    */
    @SerializedName("SmsBYOTemplateId")
    @Expose
    private String SmsBYOTemplateId;

    /**
    * <p>短信SenderId(可选,仅腾讯云国际/港澳台短信,国内必须为空)</p>
    */
    @SerializedName("SmsBYOSenderId")
    @Expose
    private String SmsBYOSenderId;

    /**
    * <p>当短信自定义模板含多个占位符时，平台只负责生成验证码值，其余占位符由调用方在此提供。  无需提供验证码对应的占位的值，验证码由云开发平台侧生成。 如果是命名占位的服务商的短信模板，这里的参数按照需要对应的占位的key和value，会按照对应的key和value在发送短信时，填充到模板中。 如果是序号占位的服务商的短信模板，这里的参数不需要key, 只需要填写对应的value, 会按照填写的顺序依次填充到模板中。</p><p>参数格式：必须是json类型的字符串</p>
    */
    @SerializedName("SmsBYOTemplateExtendParam")
    @Expose
    private String SmsBYOTemplateExtendParam;

    /**
    * <p>短信验证码发送通道类型。</p><p>枚举值：</p><ul><li>template： 自定义短信模板配置，需要配置对应的短信服务商使用<br>腾讯云 · 凭据管理服务托管（keyID(云开发平台-扩展功能-授权管理界面获取， 如果不填会默认创建一个key) + ak/sk）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;secret_key&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;,<br>  &quot;SmsBYOCredentialKeyId&quot;: &quot;smsLoginKey_tencent_cn&quot;,<br>  &quot;SmsBYOSecretId&quot;: &quot;AKID-xxx&quot;,<br>  &quot;SmsBYOSecretKey&quot;: &quot;sk-xxx&quot;<br>}<br>腾讯云 · CAM 策略授权（仅限同一个uin账号下）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;assume_role&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;<br>}</li><li>function： 使用云函数作为短信发送通道，需配合 CloudFunction 参数使用</li></ul>
    */
    @SerializedName("SmsBYOType")
    @Expose
    private String SmsBYOType;

    /**
    * <p>发送验证码的云函数名，当前仅支持 SendVerificationCode。</p><p>函数入参：</p><ul><li>Mobile：字符串（手机号，连续 E.164 格式，如 +8613800000000）</li><li>VerificationCode：字符串（验证码，如 123456）</li></ul><p>函数返回值：</p><ul><li>ErrorCode：int（0 表示成功，非 0 表示失败）</li><li>ErrorMessage：字符串（ErrorCode 非 0 时返回错误信息）</li></ul>
    */
    @SerializedName("SmsBYOFunctionName")
    @Expose
    private String SmsBYOFunctionName;

    /**
    * <p>Google 登录总开关。默认 false。关闭后 /authorize?provider=google 与 signInWithIdToken（google issuer）均不可用</p>
    */
    @SerializedName("ExternalGoogleEnabled")
    @Expose
    private Boolean ExternalGoogleEnabled;

    /**
    * <p>Google Cloud Console 创建的 OAuth Client ID（通常是 xxx.apps.googleusercontent.com）。</p>
    */
    @SerializedName("ExternalGoogleClientId")
    @Expose
    private String ExternalGoogleClientId;

    /**
    * <p>Google Client Id对应的Client Secret（GOCSPX- 前缀）。</p>
    */
    @SerializedName("ExternalGoogleSecret")
    @Expose
    private String ExternalGoogleSecret;

    /**
    * <p>Google附加的Client ID。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Web / iOS / Android 在 Google Cloud Console 是三个独立 OAuth Client，client_id 各不相同。原生端用 Google SDK 登录拿到的 id_token，其 aud 是平台自己的 client_id，不是 Web 端的。不配则报 Unacceptable audience in id_token。</p>
    */
    @SerializedName("ExternalGoogleAdditionalClientIds")
    @Expose
    private String ExternalGoogleAdditionalClientIds;

    /**
    * <p>Google跳过 OIDC id_token 的 nonce 校验。默认 false。仅当第三方端自身不回传 nonce 时才开，开启会削弱重放防护，生产不建议</p>
    */
    @SerializedName("ExternalGoogleSkipNonceCheck")
    @Expose
    private Boolean ExternalGoogleSkipNonceCheck;

    /**
     * Get <p>启用自定义OAuth Provider</p> 
     * @return CustomOauthEnabled <p>启用自定义OAuth Provider</p>
     */
    public Boolean getCustomOauthEnabled() {
        return this.CustomOauthEnabled;
    }

    /**
     * Set <p>启用自定义OAuth Provider</p>
     * @param CustomOauthEnabled <p>启用自定义OAuth Provider</p>
     */
    public void setCustomOauthEnabled(Boolean CustomOauthEnabled) {
        this.CustomOauthEnabled = CustomOauthEnabled;
    }

    /**
     * Get <p>关闭注册</p> 
     * @return DisableSignup <p>关闭注册</p>
     */
    public Boolean getDisableSignup() {
        return this.DisableSignup;
    }

    /**
     * Set <p>关闭注册</p>
     * @param DisableSignup <p>关闭注册</p>
     */
    public void setDisableSignup(Boolean DisableSignup) {
        this.DisableSignup = DisableSignup;
    }

    /**
     * Get <p>允许匿名用户</p> 
     * @return ExternalAnonymousUsersEnabled <p>允许匿名用户</p>
     */
    public Boolean getExternalAnonymousUsersEnabled() {
        return this.ExternalAnonymousUsersEnabled;
    }

    /**
     * Set <p>允许匿名用户</p>
     * @param ExternalAnonymousUsersEnabled <p>允许匿名用户</p>
     */
    public void setExternalAnonymousUsersEnabled(Boolean ExternalAnonymousUsersEnabled) {
        this.ExternalAnonymousUsersEnabled = ExternalAnonymousUsersEnabled;
    }

    /**
     * Get <p>Apple 附加client id。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Apple 的 Web 登录用 Services ID，iOS/macOS 原生「Sign in with Apple」用 App Bundle ID，两者 ID 不同，都需被接受。</p> 
     * @return ExternalAppleAdditionalClientIds <p>Apple 附加client id。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Apple 的 Web 登录用 Services ID，iOS/macOS 原生「Sign in with Apple」用 App Bundle ID，两者 ID 不同，都需被接受。</p>
     */
    public String getExternalAppleAdditionalClientIds() {
        return this.ExternalAppleAdditionalClientIds;
    }

    /**
     * Set <p>Apple 附加client id。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Apple 的 Web 登录用 Services ID，iOS/macOS 原生「Sign in with Apple」用 App Bundle ID，两者 ID 不同，都需被接受。</p>
     * @param ExternalAppleAdditionalClientIds <p>Apple 附加client id。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Apple 的 Web 登录用 Services ID，iOS/macOS 原生「Sign in with Apple」用 App Bundle ID，两者 ID 不同，都需被接受。</p>
     */
    public void setExternalAppleAdditionalClientIds(String ExternalAppleAdditionalClientIds) {
        this.ExternalAppleAdditionalClientIds = ExternalAppleAdditionalClientIds;
    }

    /**
     * Get <p>apple OAuth client id</p> 
     * @return ExternalAppleClientId <p>apple OAuth client id</p>
     */
    public String getExternalAppleClientId() {
        return this.ExternalAppleClientId;
    }

    /**
     * Set <p>apple OAuth client id</p>
     * @param ExternalAppleClientId <p>apple OAuth client id</p>
     */
    public void setExternalAppleClientId(String ExternalAppleClientId) {
        this.ExternalAppleClientId = ExternalAppleClientId;
    }

    /**
     * Get <p>apple 启用开关</p> 
     * @return ExternalAppleEnabled <p>apple 启用开关</p>
     */
    public Boolean getExternalAppleEnabled() {
        return this.ExternalAppleEnabled;
    }

    /**
     * Set <p>apple 启用开关</p>
     * @param ExternalAppleEnabled <p>apple 启用开关</p>
     */
    public void setExternalAppleEnabled(Boolean ExternalAppleEnabled) {
        this.ExternalAppleEnabled = ExternalAppleEnabled;
    }

    /**
     * Get <p>apple OAuth client secret(敏感)</p> 
     * @return ExternalAppleSecret <p>apple OAuth client secret(敏感)</p>
     */
    public String getExternalAppleSecret() {
        return this.ExternalAppleSecret;
    }

    /**
     * Set <p>apple OAuth client secret(敏感)</p>
     * @param ExternalAppleSecret <p>apple OAuth client secret(敏感)</p>
     */
    public void setExternalAppleSecret(String ExternalAppleSecret) {
        this.ExternalAppleSecret = ExternalAppleSecret;
    }

    /**
     * Get <p>启用邮箱登录</p> 
     * @return ExternalEmailEnabled <p>启用邮箱登录</p>
     */
    public Boolean getExternalEmailEnabled() {
        return this.ExternalEmailEnabled;
    }

    /**
     * Set <p>启用邮箱登录</p>
     * @param ExternalEmailEnabled <p>启用邮箱登录</p>
     */
    public void setExternalEmailEnabled(Boolean ExternalEmailEnabled) {
        this.ExternalEmailEnabled = ExternalEmailEnabled;
    }

    /**
     * Get <p>启用邮箱MagicLink</p> 
     * @return ExternalEmailMagicLinkEnabled <p>启用邮箱MagicLink</p>
     */
    public Boolean getExternalEmailMagicLinkEnabled() {
        return this.ExternalEmailMagicLinkEnabled;
    }

    /**
     * Set <p>启用邮箱MagicLink</p>
     * @param ExternalEmailMagicLinkEnabled <p>启用邮箱MagicLink</p>
     */
    public void setExternalEmailMagicLinkEnabled(Boolean ExternalEmailMagicLinkEnabled) {
        this.ExternalEmailMagicLinkEnabled = ExternalEmailMagicLinkEnabled;
    }

    /**
     * Get <p>github OAuth client id</p> 
     * @return ExternalGithubClientId <p>github OAuth client id</p>
     */
    public String getExternalGithubClientId() {
        return this.ExternalGithubClientId;
    }

    /**
     * Set <p>github OAuth client id</p>
     * @param ExternalGithubClientId <p>github OAuth client id</p>
     */
    public void setExternalGithubClientId(String ExternalGithubClientId) {
        this.ExternalGithubClientId = ExternalGithubClientId;
    }

    /**
     * Get <p>github 启用开关</p> 
     * @return ExternalGithubEnabled <p>github 启用开关</p>
     */
    public Boolean getExternalGithubEnabled() {
        return this.ExternalGithubEnabled;
    }

    /**
     * Set <p>github 启用开关</p>
     * @param ExternalGithubEnabled <p>github 启用开关</p>
     */
    public void setExternalGithubEnabled(Boolean ExternalGithubEnabled) {
        this.ExternalGithubEnabled = ExternalGithubEnabled;
    }

    /**
     * Get <p>github OAuth client secret(敏感)</p> 
     * @return ExternalGithubSecret <p>github OAuth client secret(敏感)</p>
     */
    public String getExternalGithubSecret() {
        return this.ExternalGithubSecret;
    }

    /**
     * Set <p>github OAuth client secret(敏感)</p>
     * @param ExternalGithubSecret <p>github OAuth client secret(敏感)</p>
     */
    public void setExternalGithubSecret(String ExternalGithubSecret) {
        this.ExternalGithubSecret = ExternalGithubSecret;
    }

    /**
     * Get <p>启用手机号登录</p> 
     * @return ExternalPhoneEnabled <p>启用手机号登录</p>
     */
    public Boolean getExternalPhoneEnabled() {
        return this.ExternalPhoneEnabled;
    }

    /**
     * Set <p>启用手机号登录</p>
     * @param ExternalPhoneEnabled <p>启用手机号登录</p>
     */
    public void setExternalPhoneEnabled(Boolean ExternalPhoneEnabled) {
        this.ExternalPhoneEnabled = ExternalPhoneEnabled;
    }

    /**
     * Get <p>OAuth默认回调URL</p> 
     * @return ExternalRedirectUrl <p>OAuth默认回调URL</p>
     */
    public String getExternalRedirectUrl() {
        return this.ExternalRedirectUrl;
    }

    /**
     * Set <p>OAuth默认回调URL</p>
     * @param ExternalRedirectUrl <p>OAuth默认回调URL</p>
     */
    public void setExternalRedirectUrl(String ExternalRedirectUrl) {
        this.ExternalRedirectUrl = ExternalRedirectUrl;
    }

    /**
     * Get <p>JWT过期时间(秒)</p> 
     * @return JwtExp <p>JWT过期时间(秒)</p>
     */
    public Long getJwtExp() {
        return this.JwtExp;
    }

    /**
     * Set <p>JWT过期时间(秒)</p>
     * @param JwtExp <p>JWT过期时间(秒)</p>
     */
    public void setJwtExp(Long JwtExp) {
        this.JwtExp = JwtExp;
    }

    /**
     * Get <p>允许未验证邮箱登录</p> 
     * @return MailerAllowUnverifiedEmailSignIns <p>允许未验证邮箱登录</p>
     */
    public Boolean getMailerAllowUnverifiedEmailSignIns() {
        return this.MailerAllowUnverifiedEmailSignIns;
    }

    /**
     * Set <p>允许未验证邮箱登录</p>
     * @param MailerAllowUnverifiedEmailSignIns <p>允许未验证邮箱登录</p>
     */
    public void setMailerAllowUnverifiedEmailSignIns(Boolean MailerAllowUnverifiedEmailSignIns) {
        this.MailerAllowUnverifiedEmailSignIns = MailerAllowUnverifiedEmailSignIns;
    }

    /**
     * Get <p>免邮箱验证</p> 
     * @return MailerAUTOCONFIRM <p>免邮箱验证</p>
     */
    public Boolean getMailerAUTOCONFIRM() {
        return this.MailerAUTOCONFIRM;
    }

    /**
     * Set <p>免邮箱验证</p>
     * @param MailerAUTOCONFIRM <p>免邮箱验证</p>
     */
    public void setMailerAUTOCONFIRM(Boolean MailerAUTOCONFIRM) {
        this.MailerAUTOCONFIRM = MailerAUTOCONFIRM;
    }

    /**
     * Get <p>邮件OTP过期(秒)</p> 
     * @return MailerOtpExp <p>邮件OTP过期(秒)</p>
     */
    public Long getMailerOtpExp() {
        return this.MailerOtpExp;
    }

    /**
     * Set <p>邮件OTP过期(秒)</p>
     * @param MailerOtpExp <p>邮件OTP过期(秒)</p>
     */
    public void setMailerOtpExp(Long MailerOtpExp) {
        this.MailerOtpExp = MailerOtpExp;
    }

    /**
     * Get <p>邮件OTP长度</p> 
     * @return MailerOtpLength <p>邮件OTP长度</p>
     */
    public Long getMailerOtpLength() {
        return this.MailerOtpLength;
    }

    /**
     * Set <p>邮件OTP长度</p>
     * @param MailerOtpLength <p>邮件OTP长度</p>
     */
    public void setMailerOtpLength(Long MailerOtpLength) {
        this.MailerOtpLength = MailerOtpLength;
    }

    /**
     * Get <p>安全邮箱变更</p> 
     * @return MailerSecureEmailChangeEnabled <p>安全邮箱变更</p>
     */
    public Boolean getMailerSecureEmailChangeEnabled() {
        return this.MailerSecureEmailChangeEnabled;
    }

    /**
     * Set <p>安全邮箱变更</p>
     * @param MailerSecureEmailChangeEnabled <p>安全邮箱变更</p>
     */
    public void setMailerSecureEmailChangeEnabled(Boolean MailerSecureEmailChangeEnabled) {
        this.MailerSecureEmailChangeEnabled = MailerSecureEmailChangeEnabled;
    }

    /**
     * Get <p>确认邮件主题</p> 
     * @return MailerSubjectsConfirmation <p>确认邮件主题</p>
     */
    public String getMailerSubjectsConfirmation() {
        return this.MailerSubjectsConfirmation;
    }

    /**
     * Set <p>确认邮件主题</p>
     * @param MailerSubjectsConfirmation <p>确认邮件主题</p>
     */
    public void setMailerSubjectsConfirmation(String MailerSubjectsConfirmation) {
        this.MailerSubjectsConfirmation = MailerSubjectsConfirmation;
    }

    /**
     * Get <p>邮箱变更邮件主题</p> 
     * @return MailerSubjectsEmailChange <p>邮箱变更邮件主题</p>
     */
    public String getMailerSubjectsEmailChange() {
        return this.MailerSubjectsEmailChange;
    }

    /**
     * Set <p>邮箱变更邮件主题</p>
     * @param MailerSubjectsEmailChange <p>邮箱变更邮件主题</p>
     */
    public void setMailerSubjectsEmailChange(String MailerSubjectsEmailChange) {
        this.MailerSubjectsEmailChange = MailerSubjectsEmailChange;
    }

    /**
     * Get <p>邀请邮件主题</p> 
     * @return MailerSubjectsInvite <p>邀请邮件主题</p>
     */
    public String getMailerSubjectsInvite() {
        return this.MailerSubjectsInvite;
    }

    /**
     * Set <p>邀请邮件主题</p>
     * @param MailerSubjectsInvite <p>邀请邮件主题</p>
     */
    public void setMailerSubjectsInvite(String MailerSubjectsInvite) {
        this.MailerSubjectsInvite = MailerSubjectsInvite;
    }

    /**
     * Get <p>魔法链接邮件主题</p> 
     * @return MailerSubjectsMagicLink <p>魔法链接邮件主题</p>
     */
    public String getMailerSubjectsMagicLink() {
        return this.MailerSubjectsMagicLink;
    }

    /**
     * Set <p>魔法链接邮件主题</p>
     * @param MailerSubjectsMagicLink <p>魔法链接邮件主题</p>
     */
    public void setMailerSubjectsMagicLink(String MailerSubjectsMagicLink) {
        this.MailerSubjectsMagicLink = MailerSubjectsMagicLink;
    }

    /**
     * Get <p>重认证邮件主题</p> 
     * @return MailerSubjectsREAUTHENTICATION <p>重认证邮件主题</p>
     */
    public String getMailerSubjectsREAUTHENTICATION() {
        return this.MailerSubjectsREAUTHENTICATION;
    }

    /**
     * Set <p>重认证邮件主题</p>
     * @param MailerSubjectsREAUTHENTICATION <p>重认证邮件主题</p>
     */
    public void setMailerSubjectsREAUTHENTICATION(String MailerSubjectsREAUTHENTICATION) {
        this.MailerSubjectsREAUTHENTICATION = MailerSubjectsREAUTHENTICATION;
    }

    /**
     * Get <p>密码恢复邮件主题</p> 
     * @return MailerSubjectsRecovery <p>密码恢复邮件主题</p>
     */
    public String getMailerSubjectsRecovery() {
        return this.MailerSubjectsRecovery;
    }

    /**
     * Set <p>密码恢复邮件主题</p>
     * @param MailerSubjectsRecovery <p>密码恢复邮件主题</p>
     */
    public void setMailerSubjectsRecovery(String MailerSubjectsRecovery) {
        this.MailerSubjectsRecovery = MailerSubjectsRecovery;
    }

    /**
     * Get <p>密码已变更通知邮件主题</p> 
     * @return MailerSubjectsPasswordChangedNotification <p>密码已变更通知邮件主题</p>
     */
    public String getMailerSubjectsPasswordChangedNotification() {
        return this.MailerSubjectsPasswordChangedNotification;
    }

    /**
     * Set <p>密码已变更通知邮件主题</p>
     * @param MailerSubjectsPasswordChangedNotification <p>密码已变更通知邮件主题</p>
     */
    public void setMailerSubjectsPasswordChangedNotification(String MailerSubjectsPasswordChangedNotification) {
        this.MailerSubjectsPasswordChangedNotification = MailerSubjectsPasswordChangedNotification;
    }

    /**
     * Get <p>邮箱已变更通知邮件主题</p> 
     * @return MailerSubjectsEmailChangedNotification <p>邮箱已变更通知邮件主题</p>
     */
    public String getMailerSubjectsEmailChangedNotification() {
        return this.MailerSubjectsEmailChangedNotification;
    }

    /**
     * Set <p>邮箱已变更通知邮件主题</p>
     * @param MailerSubjectsEmailChangedNotification <p>邮箱已变更通知邮件主题</p>
     */
    public void setMailerSubjectsEmailChangedNotification(String MailerSubjectsEmailChangedNotification) {
        this.MailerSubjectsEmailChangedNotification = MailerSubjectsEmailChangedNotification;
    }

    /**
     * Get <p>手机号已变更通知邮件主题</p> 
     * @return MailerSubjectsPhoneChangedNotification <p>手机号已变更通知邮件主题</p>
     */
    public String getMailerSubjectsPhoneChangedNotification() {
        return this.MailerSubjectsPhoneChangedNotification;
    }

    /**
     * Set <p>手机号已变更通知邮件主题</p>
     * @param MailerSubjectsPhoneChangedNotification <p>手机号已变更通知邮件主题</p>
     */
    public void setMailerSubjectsPhoneChangedNotification(String MailerSubjectsPhoneChangedNotification) {
        this.MailerSubjectsPhoneChangedNotification = MailerSubjectsPhoneChangedNotification;
    }

    /**
     * Get <p>身份已绑定通知邮件主题</p> 
     * @return MailerSubjectsIdentityLinkedNotification <p>身份已绑定通知邮件主题</p>
     */
    public String getMailerSubjectsIdentityLinkedNotification() {
        return this.MailerSubjectsIdentityLinkedNotification;
    }

    /**
     * Set <p>身份已绑定通知邮件主题</p>
     * @param MailerSubjectsIdentityLinkedNotification <p>身份已绑定通知邮件主题</p>
     */
    public void setMailerSubjectsIdentityLinkedNotification(String MailerSubjectsIdentityLinkedNotification) {
        this.MailerSubjectsIdentityLinkedNotification = MailerSubjectsIdentityLinkedNotification;
    }

    /**
     * Get <p>身份已解绑通知邮件主题</p> 
     * @return MailerSubjectsIdentityUnLinkedNotification <p>身份已解绑通知邮件主题</p>
     */
    public String getMailerSubjectsIdentityUnLinkedNotification() {
        return this.MailerSubjectsIdentityUnLinkedNotification;
    }

    /**
     * Set <p>身份已解绑通知邮件主题</p>
     * @param MailerSubjectsIdentityUnLinkedNotification <p>身份已解绑通知邮件主题</p>
     */
    public void setMailerSubjectsIdentityUnLinkedNotification(String MailerSubjectsIdentityUnLinkedNotification) {
        this.MailerSubjectsIdentityUnLinkedNotification = MailerSubjectsIdentityUnLinkedNotification;
    }

    /**
     * Get <p>MFA因子已绑定通知邮件主题</p> 
     * @return MailerSubjectsMfaFactorEnrolledNotification <p>MFA因子已绑定通知邮件主题</p>
     */
    public String getMailerSubjectsMfaFactorEnrolledNotification() {
        return this.MailerSubjectsMfaFactorEnrolledNotification;
    }

    /**
     * Set <p>MFA因子已绑定通知邮件主题</p>
     * @param MailerSubjectsMfaFactorEnrolledNotification <p>MFA因子已绑定通知邮件主题</p>
     */
    public void setMailerSubjectsMfaFactorEnrolledNotification(String MailerSubjectsMfaFactorEnrolledNotification) {
        this.MailerSubjectsMfaFactorEnrolledNotification = MailerSubjectsMfaFactorEnrolledNotification;
    }

    /**
     * Get <p>MFA因子已解绑通知邮件主题</p> 
     * @return MailerSubjectsMfaFactorUnEnrolledNotification <p>MFA因子已解绑通知邮件主题</p>
     */
    public String getMailerSubjectsMfaFactorUnEnrolledNotification() {
        return this.MailerSubjectsMfaFactorUnEnrolledNotification;
    }

    /**
     * Set <p>MFA因子已解绑通知邮件主题</p>
     * @param MailerSubjectsMfaFactorUnEnrolledNotification <p>MFA因子已解绑通知邮件主题</p>
     */
    public void setMailerSubjectsMfaFactorUnEnrolledNotification(String MailerSubjectsMfaFactorUnEnrolledNotification) {
        this.MailerSubjectsMfaFactorUnEnrolledNotification = MailerSubjectsMfaFactorUnEnrolledNotification;
    }

    /**
     * Get <p>确认邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_CONFIRMATION_CONTENT;非空时直接作邮件正文)</p> 
     * @return MailerTemplatesConfirmationContent <p>确认邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_CONFIRMATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public String getMailerTemplatesConfirmationContent() {
        return this.MailerTemplatesConfirmationContent;
    }

    /**
     * Set <p>确认邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_CONFIRMATION_CONTENT;非空时直接作邮件正文)</p>
     * @param MailerTemplatesConfirmationContent <p>确认邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_CONFIRMATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public void setMailerTemplatesConfirmationContent(String MailerTemplatesConfirmationContent) {
        this.MailerTemplatesConfirmationContent = MailerTemplatesConfirmationContent;
    }

    /**
     * Get <p>邮箱变更邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_EMAIL_CHANGE_CONTENT;非空时直接作邮件正文)</p> 
     * @return MailerTemplatesEmailChangeContent <p>邮箱变更邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_EMAIL_CHANGE_CONTENT;非空时直接作邮件正文)</p>
     */
    public String getMailerTemplatesEmailChangeContent() {
        return this.MailerTemplatesEmailChangeContent;
    }

    /**
     * Set <p>邮箱变更邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_EMAIL_CHANGE_CONTENT;非空时直接作邮件正文)</p>
     * @param MailerTemplatesEmailChangeContent <p>邮箱变更邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_EMAIL_CHANGE_CONTENT;非空时直接作邮件正文)</p>
     */
    public void setMailerTemplatesEmailChangeContent(String MailerTemplatesEmailChangeContent) {
        this.MailerTemplatesEmailChangeContent = MailerTemplatesEmailChangeContent;
    }

    /**
     * Get <p>邀请邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_INVITE_CONTENT;非空时直接作邮件正文)</p> 
     * @return MailerTemplatesInviteContent <p>邀请邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_INVITE_CONTENT;非空时直接作邮件正文)</p>
     */
    public String getMailerTemplatesInviteContent() {
        return this.MailerTemplatesInviteContent;
    }

    /**
     * Set <p>邀请邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_INVITE_CONTENT;非空时直接作邮件正文)</p>
     * @param MailerTemplatesInviteContent <p>邀请邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_INVITE_CONTENT;非空时直接作邮件正文)</p>
     */
    public void setMailerTemplatesInviteContent(String MailerTemplatesInviteContent) {
        this.MailerTemplatesInviteContent = MailerTemplatesInviteContent;
    }

    /**
     * Get <p>魔法链接邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_MAGIC_LINK_CONTENT;非空时直接作邮件正文)</p> 
     * @return MailerTemplatesMagicLinkContent <p>魔法链接邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_MAGIC_LINK_CONTENT;非空时直接作邮件正文)</p>
     */
    public String getMailerTemplatesMagicLinkContent() {
        return this.MailerTemplatesMagicLinkContent;
    }

    /**
     * Set <p>魔法链接邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_MAGIC_LINK_CONTENT;非空时直接作邮件正文)</p>
     * @param MailerTemplatesMagicLinkContent <p>魔法链接邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_MAGIC_LINK_CONTENT;非空时直接作邮件正文)</p>
     */
    public void setMailerTemplatesMagicLinkContent(String MailerTemplatesMagicLinkContent) {
        this.MailerTemplatesMagicLinkContent = MailerTemplatesMagicLinkContent;
    }

    /**
     * Get <p>重认证邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_REAUTHENTICATION_CONTENT;非空时直接作邮件正文)</p> 
     * @return MailerTemplatesREAUTHENTICATIONContent <p>重认证邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_REAUTHENTICATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public String getMailerTemplatesREAUTHENTICATIONContent() {
        return this.MailerTemplatesREAUTHENTICATIONContent;
    }

    /**
     * Set <p>重认证邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_REAUTHENTICATION_CONTENT;非空时直接作邮件正文)</p>
     * @param MailerTemplatesREAUTHENTICATIONContent <p>重认证邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_REAUTHENTICATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public void setMailerTemplatesREAUTHENTICATIONContent(String MailerTemplatesREAUTHENTICATIONContent) {
        this.MailerTemplatesREAUTHENTICATIONContent = MailerTemplatesREAUTHENTICATIONContent;
    }

    /**
     * Get <p>密码恢复邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_RECOVERY_CONTENT;非空时直接作邮件正文)</p> 
     * @return MailerTemplatesRecoveryContent <p>密码恢复邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_RECOVERY_CONTENT;非空时直接作邮件正文)</p>
     */
    public String getMailerTemplatesRecoveryContent() {
        return this.MailerTemplatesRecoveryContent;
    }

    /**
     * Set <p>密码恢复邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_RECOVERY_CONTENT;非空时直接作邮件正文)</p>
     * @param MailerTemplatesRecoveryContent <p>密码恢复邮件模板正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_RECOVERY_CONTENT;非空时直接作邮件正文)</p>
     */
    public void setMailerTemplatesRecoveryContent(String MailerTemplatesRecoveryContent) {
        this.MailerTemplatesRecoveryContent = MailerTemplatesRecoveryContent;
    }

    /**
     * Get <p>密码已变更通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_PASSWORD_CHANGED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p> 
     * @return MailerTemplatesPasswordChangedNotificationContent <p>密码已变更通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_PASSWORD_CHANGED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public String getMailerTemplatesPasswordChangedNotificationContent() {
        return this.MailerTemplatesPasswordChangedNotificationContent;
    }

    /**
     * Set <p>密码已变更通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_PASSWORD_CHANGED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     * @param MailerTemplatesPasswordChangedNotificationContent <p>密码已变更通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_PASSWORD_CHANGED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public void setMailerTemplatesPasswordChangedNotificationContent(String MailerTemplatesPasswordChangedNotificationContent) {
        this.MailerTemplatesPasswordChangedNotificationContent = MailerTemplatesPasswordChangedNotificationContent;
    }

    /**
     * Get <p>邮箱已变更通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_EMAIL_CHANGED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p> 
     * @return MailerTemplatesEmailChangedNotificationContent <p>邮箱已变更通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_EMAIL_CHANGED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public String getMailerTemplatesEmailChangedNotificationContent() {
        return this.MailerTemplatesEmailChangedNotificationContent;
    }

    /**
     * Set <p>邮箱已变更通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_EMAIL_CHANGED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     * @param MailerTemplatesEmailChangedNotificationContent <p>邮箱已变更通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_EMAIL_CHANGED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public void setMailerTemplatesEmailChangedNotificationContent(String MailerTemplatesEmailChangedNotificationContent) {
        this.MailerTemplatesEmailChangedNotificationContent = MailerTemplatesEmailChangedNotificationContent;
    }

    /**
     * Get <p>手机号已变更通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_PHONE_CHANGED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p> 
     * @return MailerTemplatesPhoneChangedNotificationContent <p>手机号已变更通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_PHONE_CHANGED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public String getMailerTemplatesPhoneChangedNotificationContent() {
        return this.MailerTemplatesPhoneChangedNotificationContent;
    }

    /**
     * Set <p>手机号已变更通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_PHONE_CHANGED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     * @param MailerTemplatesPhoneChangedNotificationContent <p>手机号已变更通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_PHONE_CHANGED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public void setMailerTemplatesPhoneChangedNotificationContent(String MailerTemplatesPhoneChangedNotificationContent) {
        this.MailerTemplatesPhoneChangedNotificationContent = MailerTemplatesPhoneChangedNotificationContent;
    }

    /**
     * Get <p>身份已绑定通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_IDENTITY_LINKED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p> 
     * @return MailerTemplatesIdentityLinkedNotificationContent <p>身份已绑定通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_IDENTITY_LINKED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public String getMailerTemplatesIdentityLinkedNotificationContent() {
        return this.MailerTemplatesIdentityLinkedNotificationContent;
    }

    /**
     * Set <p>身份已绑定通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_IDENTITY_LINKED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     * @param MailerTemplatesIdentityLinkedNotificationContent <p>身份已绑定通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_IDENTITY_LINKED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public void setMailerTemplatesIdentityLinkedNotificationContent(String MailerTemplatesIdentityLinkedNotificationContent) {
        this.MailerTemplatesIdentityLinkedNotificationContent = MailerTemplatesIdentityLinkedNotificationContent;
    }

    /**
     * Get <p>身份已解绑通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_IDENTITY_UNLINKED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p> 
     * @return MailerTemplatesIdentityUnLinkedNotificationContent <p>身份已解绑通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_IDENTITY_UNLINKED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public String getMailerTemplatesIdentityUnLinkedNotificationContent() {
        return this.MailerTemplatesIdentityUnLinkedNotificationContent;
    }

    /**
     * Set <p>身份已解绑通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_IDENTITY_UNLINKED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     * @param MailerTemplatesIdentityUnLinkedNotificationContent <p>身份已解绑通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_IDENTITY_UNLINKED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public void setMailerTemplatesIdentityUnLinkedNotificationContent(String MailerTemplatesIdentityUnLinkedNotificationContent) {
        this.MailerTemplatesIdentityUnLinkedNotificationContent = MailerTemplatesIdentityUnLinkedNotificationContent;
    }

    /**
     * Get <p>MFA因子已绑定通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_MFA_FACTOR_ENROLLED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p> 
     * @return MailerTemplatesMfaFactorEnrolledNotificationContent <p>MFA因子已绑定通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_MFA_FACTOR_ENROLLED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public String getMailerTemplatesMfaFactorEnrolledNotificationContent() {
        return this.MailerTemplatesMfaFactorEnrolledNotificationContent;
    }

    /**
     * Set <p>MFA因子已绑定通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_MFA_FACTOR_ENROLLED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     * @param MailerTemplatesMfaFactorEnrolledNotificationContent <p>MFA因子已绑定通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_MFA_FACTOR_ENROLLED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public void setMailerTemplatesMfaFactorEnrolledNotificationContent(String MailerTemplatesMfaFactorEnrolledNotificationContent) {
        this.MailerTemplatesMfaFactorEnrolledNotificationContent = MailerTemplatesMfaFactorEnrolledNotificationContent;
    }

    /**
     * Get <p>MFA因子已解绑通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_MFA_FACTOR_UNENROLLED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p> 
     * @return MailerTemplatesMfaFactorUnEnrolledNotificationContent <p>MFA因子已解绑通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_MFA_FACTOR_UNENROLLED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public String getMailerTemplatesMfaFactorUnEnrolledNotificationContent() {
        return this.MailerTemplatesMfaFactorUnEnrolledNotificationContent;
    }

    /**
     * Set <p>MFA因子已解绑通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_MFA_FACTOR_UNENROLLED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     * @param MailerTemplatesMfaFactorUnEnrolledNotificationContent <p>MFA因子已解绑通知邮件正文(内联HTML,对齐Supabase Management API的MAILER_TEMPLATES_MFA_FACTOR_UNENROLLED_NOTIFICATION_CONTENT;非空时直接作邮件正文)</p>
     */
    public void setMailerTemplatesMfaFactorUnEnrolledNotificationContent(String MailerTemplatesMfaFactorUnEnrolledNotificationContent) {
        this.MailerTemplatesMfaFactorUnEnrolledNotificationContent = MailerTemplatesMfaFactorUnEnrolledNotificationContent;
    }

    /**
     * Get <p>启用密码已变更通知邮件(对齐Supabase MAILER_NOTIFICATIONS_PASSWORD_CHANGED_ENABLED)</p> 
     * @return MailerNotificationsPasswordChangedEnabled <p>启用密码已变更通知邮件(对齐Supabase MAILER_NOTIFICATIONS_PASSWORD_CHANGED_ENABLED)</p>
     */
    public Boolean getMailerNotificationsPasswordChangedEnabled() {
        return this.MailerNotificationsPasswordChangedEnabled;
    }

    /**
     * Set <p>启用密码已变更通知邮件(对齐Supabase MAILER_NOTIFICATIONS_PASSWORD_CHANGED_ENABLED)</p>
     * @param MailerNotificationsPasswordChangedEnabled <p>启用密码已变更通知邮件(对齐Supabase MAILER_NOTIFICATIONS_PASSWORD_CHANGED_ENABLED)</p>
     */
    public void setMailerNotificationsPasswordChangedEnabled(Boolean MailerNotificationsPasswordChangedEnabled) {
        this.MailerNotificationsPasswordChangedEnabled = MailerNotificationsPasswordChangedEnabled;
    }

    /**
     * Get <p>启用邮箱已变更通知邮件(对齐Supabase MAILER_NOTIFICATIONS_EMAIL_CHANGED_ENABLED)</p> 
     * @return MailerNotificationsEmailChangedEnabled <p>启用邮箱已变更通知邮件(对齐Supabase MAILER_NOTIFICATIONS_EMAIL_CHANGED_ENABLED)</p>
     */
    public Boolean getMailerNotificationsEmailChangedEnabled() {
        return this.MailerNotificationsEmailChangedEnabled;
    }

    /**
     * Set <p>启用邮箱已变更通知邮件(对齐Supabase MAILER_NOTIFICATIONS_EMAIL_CHANGED_ENABLED)</p>
     * @param MailerNotificationsEmailChangedEnabled <p>启用邮箱已变更通知邮件(对齐Supabase MAILER_NOTIFICATIONS_EMAIL_CHANGED_ENABLED)</p>
     */
    public void setMailerNotificationsEmailChangedEnabled(Boolean MailerNotificationsEmailChangedEnabled) {
        this.MailerNotificationsEmailChangedEnabled = MailerNotificationsEmailChangedEnabled;
    }

    /**
     * Get <p>启用手机号已变更通知邮件(对齐Supabase MAILER_NOTIFICATIONS_PHONE_CHANGED_ENABLED)</p> 
     * @return MailerNotificationsPhoneChangedEnabled <p>启用手机号已变更通知邮件(对齐Supabase MAILER_NOTIFICATIONS_PHONE_CHANGED_ENABLED)</p>
     */
    public Boolean getMailerNotificationsPhoneChangedEnabled() {
        return this.MailerNotificationsPhoneChangedEnabled;
    }

    /**
     * Set <p>启用手机号已变更通知邮件(对齐Supabase MAILER_NOTIFICATIONS_PHONE_CHANGED_ENABLED)</p>
     * @param MailerNotificationsPhoneChangedEnabled <p>启用手机号已变更通知邮件(对齐Supabase MAILER_NOTIFICATIONS_PHONE_CHANGED_ENABLED)</p>
     */
    public void setMailerNotificationsPhoneChangedEnabled(Boolean MailerNotificationsPhoneChangedEnabled) {
        this.MailerNotificationsPhoneChangedEnabled = MailerNotificationsPhoneChangedEnabled;
    }

    /**
     * Get <p>启用身份已绑定通知邮件(对齐Supabase MAILER_NOTIFICATIONS_IDENTITY_LINKED_ENABLED)</p> 
     * @return MailerNotificationsIdentityLinkedEnabled <p>启用身份已绑定通知邮件(对齐Supabase MAILER_NOTIFICATIONS_IDENTITY_LINKED_ENABLED)</p>
     */
    public Boolean getMailerNotificationsIdentityLinkedEnabled() {
        return this.MailerNotificationsIdentityLinkedEnabled;
    }

    /**
     * Set <p>启用身份已绑定通知邮件(对齐Supabase MAILER_NOTIFICATIONS_IDENTITY_LINKED_ENABLED)</p>
     * @param MailerNotificationsIdentityLinkedEnabled <p>启用身份已绑定通知邮件(对齐Supabase MAILER_NOTIFICATIONS_IDENTITY_LINKED_ENABLED)</p>
     */
    public void setMailerNotificationsIdentityLinkedEnabled(Boolean MailerNotificationsIdentityLinkedEnabled) {
        this.MailerNotificationsIdentityLinkedEnabled = MailerNotificationsIdentityLinkedEnabled;
    }

    /**
     * Get <p>启用身份已解绑通知邮件(对齐Supabase MAILER_NOTIFICATIONS_IDENTITY_UNLINKED_ENABLED)</p> 
     * @return MailerNotificationsIdentityUnLinkedEnabled <p>启用身份已解绑通知邮件(对齐Supabase MAILER_NOTIFICATIONS_IDENTITY_UNLINKED_ENABLED)</p>
     */
    public Boolean getMailerNotificationsIdentityUnLinkedEnabled() {
        return this.MailerNotificationsIdentityUnLinkedEnabled;
    }

    /**
     * Set <p>启用身份已解绑通知邮件(对齐Supabase MAILER_NOTIFICATIONS_IDENTITY_UNLINKED_ENABLED)</p>
     * @param MailerNotificationsIdentityUnLinkedEnabled <p>启用身份已解绑通知邮件(对齐Supabase MAILER_NOTIFICATIONS_IDENTITY_UNLINKED_ENABLED)</p>
     */
    public void setMailerNotificationsIdentityUnLinkedEnabled(Boolean MailerNotificationsIdentityUnLinkedEnabled) {
        this.MailerNotificationsIdentityUnLinkedEnabled = MailerNotificationsIdentityUnLinkedEnabled;
    }

    /**
     * Get <p>启用MFA因子已绑定通知邮件(对齐Supabase MAILER_NOTIFICATIONS_MFA_FACTOR_ENROLLED_ENABLED)</p> 
     * @return MailerNotificationsMfaFactorEnrolledEnabled <p>启用MFA因子已绑定通知邮件(对齐Supabase MAILER_NOTIFICATIONS_MFA_FACTOR_ENROLLED_ENABLED)</p>
     */
    public Boolean getMailerNotificationsMfaFactorEnrolledEnabled() {
        return this.MailerNotificationsMfaFactorEnrolledEnabled;
    }

    /**
     * Set <p>启用MFA因子已绑定通知邮件(对齐Supabase MAILER_NOTIFICATIONS_MFA_FACTOR_ENROLLED_ENABLED)</p>
     * @param MailerNotificationsMfaFactorEnrolledEnabled <p>启用MFA因子已绑定通知邮件(对齐Supabase MAILER_NOTIFICATIONS_MFA_FACTOR_ENROLLED_ENABLED)</p>
     */
    public void setMailerNotificationsMfaFactorEnrolledEnabled(Boolean MailerNotificationsMfaFactorEnrolledEnabled) {
        this.MailerNotificationsMfaFactorEnrolledEnabled = MailerNotificationsMfaFactorEnrolledEnabled;
    }

    /**
     * Get <p>启用MFA因子已解绑通知邮件(对齐Supabase MAILER_NOTIFICATIONS_MFA_FACTOR_UNENROLLED_ENABLED)</p> 
     * @return MailerNotificationsMfaFactorUnEnrolledEnabled <p>启用MFA因子已解绑通知邮件(对齐Supabase MAILER_NOTIFICATIONS_MFA_FACTOR_UNENROLLED_ENABLED)</p>
     */
    public Boolean getMailerNotificationsMfaFactorUnEnrolledEnabled() {
        return this.MailerNotificationsMfaFactorUnEnrolledEnabled;
    }

    /**
     * Set <p>启用MFA因子已解绑通知邮件(对齐Supabase MAILER_NOTIFICATIONS_MFA_FACTOR_UNENROLLED_ENABLED)</p>
     * @param MailerNotificationsMfaFactorUnEnrolledEnabled <p>启用MFA因子已解绑通知邮件(对齐Supabase MAILER_NOTIFICATIONS_MFA_FACTOR_UNENROLLED_ENABLED)</p>
     */
    public void setMailerNotificationsMfaFactorUnEnrolledEnabled(Boolean MailerNotificationsMfaFactorUnEnrolledEnabled) {
        this.MailerNotificationsMfaFactorUnEnrolledEnabled = MailerNotificationsMfaFactorUnEnrolledEnabled;
    }

    /**
     * Get <p>确认邮件回跳URL相对路径</p> 
     * @return MailerUrlPathsConfirmation <p>确认邮件回跳URL相对路径</p>
     */
    public String getMailerUrlPathsConfirmation() {
        return this.MailerUrlPathsConfirmation;
    }

    /**
     * Set <p>确认邮件回跳URL相对路径</p>
     * @param MailerUrlPathsConfirmation <p>确认邮件回跳URL相对路径</p>
     */
    public void setMailerUrlPathsConfirmation(String MailerUrlPathsConfirmation) {
        this.MailerUrlPathsConfirmation = MailerUrlPathsConfirmation;
    }

    /**
     * Get <p>邮箱变更邮件回跳URL相对路径</p> 
     * @return MailerUrlPathsEmailChange <p>邮箱变更邮件回跳URL相对路径</p>
     */
    public String getMailerUrlPathsEmailChange() {
        return this.MailerUrlPathsEmailChange;
    }

    /**
     * Set <p>邮箱变更邮件回跳URL相对路径</p>
     * @param MailerUrlPathsEmailChange <p>邮箱变更邮件回跳URL相对路径</p>
     */
    public void setMailerUrlPathsEmailChange(String MailerUrlPathsEmailChange) {
        this.MailerUrlPathsEmailChange = MailerUrlPathsEmailChange;
    }

    /**
     * Get <p>邀请邮件回跳URL相对路径</p> 
     * @return MailerUrlPathsInvite <p>邀请邮件回跳URL相对路径</p>
     */
    public String getMailerUrlPathsInvite() {
        return this.MailerUrlPathsInvite;
    }

    /**
     * Set <p>邀请邮件回跳URL相对路径</p>
     * @param MailerUrlPathsInvite <p>邀请邮件回跳URL相对路径</p>
     */
    public void setMailerUrlPathsInvite(String MailerUrlPathsInvite) {
        this.MailerUrlPathsInvite = MailerUrlPathsInvite;
    }

    /**
     * Get <p>密码恢复邮件回跳URL相对路径</p> 
     * @return MailerUrlPathsRecovery <p>密码恢复邮件回跳URL相对路径</p>
     */
    public String getMailerUrlPathsRecovery() {
        return this.MailerUrlPathsRecovery;
    }

    /**
     * Set <p>密码恢复邮件回跳URL相对路径</p>
     * @param MailerUrlPathsRecovery <p>密码恢复邮件回跳URL相对路径</p>
     */
    public void setMailerUrlPathsRecovery(String MailerUrlPathsRecovery) {
        this.MailerUrlPathsRecovery = MailerUrlPathsRecovery;
    }

    /**
     * Get <p>密码最短长度</p> 
     * @return PasswordMinLength <p>密码最短长度</p>
     */
    public Long getPasswordMinLength() {
        return this.PasswordMinLength;
    }

    /**
     * Set <p>密码最短长度</p>
     * @param PasswordMinLength <p>密码最短长度</p>
     */
    public void setPasswordMinLength(Long PasswordMinLength) {
        this.PasswordMinLength = PasswordMinLength;
    }

    /**
     * Get <p>密码必需字符类别</p> 
     * @return PasswordRequiredCharacters <p>密码必需字符类别</p>
     */
    public String getPasswordRequiredCharacters() {
        return this.PasswordRequiredCharacters;
    }

    /**
     * Set <p>密码必需字符类别</p>
     * @param PasswordRequiredCharacters <p>密码必需字符类别</p>
     */
    public void setPasswordRequiredCharacters(String PasswordRequiredCharacters) {
        this.PasswordRequiredCharacters = PasswordRequiredCharacters;
    }

    /**
     * Get <p>匿名用户请求上限</p> 
     * @return RateLimitAnonymousUsers <p>匿名用户请求上限</p>
     */
    public Long getRateLimitAnonymousUsers() {
        return this.RateLimitAnonymousUsers;
    }

    /**
     * Set <p>匿名用户请求上限</p>
     * @param RateLimitAnonymousUsers <p>匿名用户请求上限</p>
     */
    public void setRateLimitAnonymousUsers(Long RateLimitAnonymousUsers) {
        this.RateLimitAnonymousUsers = RateLimitAnonymousUsers;
    }

    /**
     * Get <p>每小时发信上限</p> 
     * @return RateLimitEmailSent <p>每小时发信上限</p>
     */
    public Long getRateLimitEmailSent() {
        return this.RateLimitEmailSent;
    }

    /**
     * Set <p>每小时发信上限</p>
     * @param RateLimitEmailSent <p>每小时发信上限</p>
     */
    public void setRateLimitEmailSent(Long RateLimitEmailSent) {
        this.RateLimitEmailSent = RateLimitEmailSent;
    }

    /**
     * Get <p>每小时OTP上限</p> 
     * @return RateLimitOtp <p>每小时OTP上限</p>
     */
    public Long getRateLimitOtp() {
        return this.RateLimitOtp;
    }

    /**
     * Set <p>每小时OTP上限</p>
     * @param RateLimitOtp <p>每小时OTP上限</p>
     */
    public void setRateLimitOtp(Long RateLimitOtp) {
        this.RateLimitOtp = RateLimitOtp;
    }

    /**
     * Get <p>每小时发短信上限</p> 
     * @return RateLimitSmsSent <p>每小时发短信上限</p>
     */
    public Long getRateLimitSmsSent() {
        return this.RateLimitSmsSent;
    }

    /**
     * Set <p>每小时发短信上限</p>
     * @param RateLimitSmsSent <p>每小时发短信上限</p>
     */
    public void setRateLimitSmsSent(Long RateLimitSmsSent) {
        this.RateLimitSmsSent = RateLimitSmsSent;
    }

    /**
     * Get <p>5分钟token refresh上限</p> 
     * @return RateLimitTokenRefresh <p>5分钟token refresh上限</p>
     */
    public Long getRateLimitTokenRefresh() {
        return this.RateLimitTokenRefresh;
    }

    /**
     * Set <p>5分钟token refresh上限</p>
     * @param RateLimitTokenRefresh <p>5分钟token refresh上限</p>
     */
    public void setRateLimitTokenRefresh(Long RateLimitTokenRefresh) {
        this.RateLimitTokenRefresh = RateLimitTokenRefresh;
    }

    /**
     * Get <p>5分钟verify上限</p> 
     * @return RateLimitVerify <p>5分钟verify上限</p>
     */
    public Long getRateLimitVerify() {
        return this.RateLimitVerify;
    }

    /**
     * Set <p>5分钟verify上限</p>
     * @param RateLimitVerify <p>5分钟verify上限</p>
     */
    public void setRateLimitVerify(Long RateLimitVerify) {
        this.RateLimitVerify = RateLimitVerify;
    }

    /**
     * Get <p>允许加密断言</p> 
     * @return SamlAllowEncryptedAssertions <p>允许加密断言</p>
     */
    public Boolean getSamlAllowEncryptedAssertions() {
        return this.SamlAllowEncryptedAssertions;
    }

    /**
     * Set <p>允许加密断言</p>
     * @param SamlAllowEncryptedAssertions <p>允许加密断言</p>
     */
    public void setSamlAllowEncryptedAssertions(Boolean SamlAllowEncryptedAssertions) {
        this.SamlAllowEncryptedAssertions = SamlAllowEncryptedAssertions;
    }

    /**
     * Get <p>启用SAML</p> 
     * @return SamlEnabled <p>启用SAML</p>
     */
    public Boolean getSamlEnabled() {
        return this.SamlEnabled;
    }

    /**
     * Set <p>启用SAML</p>
     * @param SamlEnabled <p>启用SAML</p>
     */
    public void setSamlEnabled(Boolean SamlEnabled) {
        this.SamlEnabled = SamlEnabled;
    }

    /**
     * Get <p>SAML对外URL</p> 
     * @return SamlExternalUrl <p>SAML对外URL</p>
     */
    public String getSamlExternalUrl() {
        return this.SamlExternalUrl;
    }

    /**
     * Set <p>SAML对外URL</p>
     * @param SamlExternalUrl <p>SAML对外URL</p>
     */
    public void setSamlExternalUrl(String SamlExternalUrl) {
        this.SamlExternalUrl = SamlExternalUrl;
    }

    /**
     * Get <p>启用CAPTCHA</p> 
     * @return SecurityCaptchaEnabled <p>启用CAPTCHA</p>
     */
    public Boolean getSecurityCaptchaEnabled() {
        return this.SecurityCaptchaEnabled;
    }

    /**
     * Set <p>启用CAPTCHA</p>
     * @param SecurityCaptchaEnabled <p>启用CAPTCHA</p>
     */
    public void setSecurityCaptchaEnabled(Boolean SecurityCaptchaEnabled) {
        this.SecurityCaptchaEnabled = SecurityCaptchaEnabled;
    }

    /**
     * Get <p>CAPTCHA提供商(hcaptcha/turnstile)</p> 
     * @return SecurityCaptchaProvider <p>CAPTCHA提供商(hcaptcha/turnstile)</p>
     */
    public String getSecurityCaptchaProvider() {
        return this.SecurityCaptchaProvider;
    }

    /**
     * Set <p>CAPTCHA提供商(hcaptcha/turnstile)</p>
     * @param SecurityCaptchaProvider <p>CAPTCHA提供商(hcaptcha/turnstile)</p>
     */
    public void setSecurityCaptchaProvider(String SecurityCaptchaProvider) {
        this.SecurityCaptchaProvider = SecurityCaptchaProvider;
    }

    /**
     * Get <p>CAPTCHA密钥(敏感)</p> 
     * @return SecurityCaptchaSecret <p>CAPTCHA密钥(敏感)</p>
     */
    public String getSecurityCaptchaSecret() {
        return this.SecurityCaptchaSecret;
    }

    /**
     * Set <p>CAPTCHA密钥(敏感)</p>
     * @param SecurityCaptchaSecret <p>CAPTCHA密钥(敏感)</p>
     */
    public void setSecurityCaptchaSecret(String SecurityCaptchaSecret) {
        this.SecurityCaptchaSecret = SecurityCaptchaSecret;
    }

    /**
     * Get <p>允许手动绑定identity</p> 
     * @return SecurityManualLinkingEnabled <p>允许手动绑定identity</p>
     */
    public Boolean getSecurityManualLinkingEnabled() {
        return this.SecurityManualLinkingEnabled;
    }

    /**
     * Set <p>允许手动绑定identity</p>
     * @param SecurityManualLinkingEnabled <p>允许手动绑定identity</p>
     */
    public void setSecurityManualLinkingEnabled(Boolean SecurityManualLinkingEnabled) {
        this.SecurityManualLinkingEnabled = SecurityManualLinkingEnabled;
    }

    /**
     * Get <p>refresh token复用窗口(秒)</p> 
     * @return SecurityRefreshTokenReuseInterval <p>refresh token复用窗口(秒)</p>
     */
    public Long getSecurityRefreshTokenReuseInterval() {
        return this.SecurityRefreshTokenReuseInterval;
    }

    /**
     * Set <p>refresh token复用窗口(秒)</p>
     * @param SecurityRefreshTokenReuseInterval <p>refresh token复用窗口(秒)</p>
     */
    public void setSecurityRefreshTokenReuseInterval(Long SecurityRefreshTokenReuseInterval) {
        this.SecurityRefreshTokenReuseInterval = SecurityRefreshTokenReuseInterval;
    }

    /**
     * Get <p>SecurityUpdatePwdReAuth</p> 
     * @return SecurityUpdatePwdReAuth <p>SecurityUpdatePwdReAuth</p>
     */
    public Boolean getSecurityUpdatePwdReAuth() {
        return this.SecurityUpdatePwdReAuth;
    }

    /**
     * Set <p>SecurityUpdatePwdReAuth</p>
     * @param SecurityUpdatePwdReAuth <p>SecurityUpdatePwdReAuth</p>
     */
    public void setSecurityUpdatePwdReAuth(Boolean SecurityUpdatePwdReAuth) {
        this.SecurityUpdatePwdReAuth = SecurityUpdatePwdReAuth;
    }

    /**
     * Get <p>主站URL</p> 
     * @return SiteUrl <p>主站URL</p>
     */
    public String getSiteUrl() {
        return this.SiteUrl;
    }

    /**
     * Set <p>主站URL</p>
     * @param SiteUrl <p>主站URL</p>
     */
    public void setSiteUrl(String SiteUrl) {
        this.SiteUrl = SiteUrl;
    }

    /**
     * Get <p>是否免短信验证直接确认手机号</p> 
     * @return SmsAUTOCONFIRM <p>是否免短信验证直接确认手机号</p>
     */
    public Boolean getSmsAUTOCONFIRM() {
        return this.SmsAUTOCONFIRM;
    }

    /**
     * Set <p>是否免短信验证直接确认手机号</p>
     * @param SmsAUTOCONFIRM <p>是否免短信验证直接确认手机号</p>
     */
    public void setSmsAUTOCONFIRM(Boolean SmsAUTOCONFIRM) {
        this.SmsAUTOCONFIRM = SmsAUTOCONFIRM;
    }

    /**
     * Get <p>同一手机号最短发信间隔(秒)</p> 
     * @return SmsMaxFrequency <p>同一手机号最短发信间隔(秒)</p>
     */
    public Long getSmsMaxFrequency() {
        return this.SmsMaxFrequency;
    }

    /**
     * Set <p>同一手机号最短发信间隔(秒)</p>
     * @param SmsMaxFrequency <p>同一手机号最短发信间隔(秒)</p>
     */
    public void setSmsMaxFrequency(Long SmsMaxFrequency) {
        this.SmsMaxFrequency = SmsMaxFrequency;
    }

    /**
     * Get <p>短信OTP过期时间(秒)</p> 
     * @return SmsOtpExp <p>短信OTP过期时间(秒)</p>
     */
    public Long getSmsOtpExp() {
        return this.SmsOtpExp;
    }

    /**
     * Set <p>短信OTP过期时间(秒)</p>
     * @param SmsOtpExp <p>短信OTP过期时间(秒)</p>
     */
    public void setSmsOtpExp(Long SmsOtpExp) {
        this.SmsOtpExp = SmsOtpExp;
    }

    /**
     * Get <p>短信OTP长度</p> 
     * @return SmsOtpLength <p>短信OTP长度</p>
     */
    public Long getSmsOtpLength() {
        return this.SmsOtpLength;
    }

    /**
     * Set <p>短信OTP长度</p>
     * @param SmsOtpLength <p>短信OTP长度</p>
     */
    public void setSmsOtpLength(Long SmsOtpLength) {
        this.SmsOtpLength = SmsOtpLength;
    }

    /**
     * Get <p>短信服务商(twilio/messagebird/textlocal/vonage等)</p> 
     * @return SmsProvider <p>短信服务商(twilio/messagebird/textlocal/vonage等)</p>
     */
    public String getSmsProvider() {
        return this.SmsProvider;
    }

    /**
     * Set <p>短信服务商(twilio/messagebird/textlocal/vonage等)</p>
     * @param SmsProvider <p>短信服务商(twilio/messagebird/textlocal/vonage等)</p>
     */
    public void setSmsProvider(String SmsProvider) {
        this.SmsProvider = SmsProvider;
    }

    /**
     * Get <p>测试用固定OTP(手机号:验证码,多个逗号分隔)</p> 
     * @return SmsTestOtp <p>测试用固定OTP(手机号:验证码,多个逗号分隔)</p>
     */
    public String getSmsTestOtp() {
        return this.SmsTestOtp;
    }

    /**
     * Set <p>测试用固定OTP(手机号:验证码,多个逗号分隔)</p>
     * @param SmsTestOtp <p>测试用固定OTP(手机号:验证码,多个逗号分隔)</p>
     */
    public void setSmsTestOtp(String SmsTestOtp) {
        this.SmsTestOtp = SmsTestOtp;
    }

    /**
     * Get <p>SMTP管理员邮箱</p> 
     * @return SmtpAdminEmail <p>SMTP管理员邮箱</p>
     */
    public String getSmtpAdminEmail() {
        return this.SmtpAdminEmail;
    }

    /**
     * Set <p>SMTP管理员邮箱</p>
     * @param SmtpAdminEmail <p>SMTP管理员邮箱</p>
     */
    public void setSmtpAdminEmail(String SmtpAdminEmail) {
        this.SmtpAdminEmail = SmtpAdminEmail;
    }

    /**
     * Get <p>自定义SMTP头(JSON)</p> 
     * @return SmtpHeaders <p>自定义SMTP头(JSON)</p>
     */
    public String getSmtpHeaders() {
        return this.SmtpHeaders;
    }

    /**
     * Set <p>自定义SMTP头(JSON)</p>
     * @param SmtpHeaders <p>自定义SMTP头(JSON)</p>
     */
    public void setSmtpHeaders(String SmtpHeaders) {
        this.SmtpHeaders = SmtpHeaders;
    }

    /**
     * Get <p>SMTP主机</p> 
     * @return SmtpHost <p>SMTP主机</p>
     */
    public String getSmtpHost() {
        return this.SmtpHost;
    }

    /**
     * Set <p>SMTP主机</p>
     * @param SmtpHost <p>SMTP主机</p>
     */
    public void setSmtpHost(String SmtpHost) {
        this.SmtpHost = SmtpHost;
    }

    /**
     * Get <p>SMTP日志</p> 
     * @return SmtpLoggingEnabled <p>SMTP日志</p>
     */
    public Boolean getSmtpLoggingEnabled() {
        return this.SmtpLoggingEnabled;
    }

    /**
     * Set <p>SMTP日志</p>
     * @param SmtpLoggingEnabled <p>SMTP日志</p>
     */
    public void setSmtpLoggingEnabled(Boolean SmtpLoggingEnabled) {
        this.SmtpLoggingEnabled = SmtpLoggingEnabled;
    }

    /**
     * Get <p>最短发信间隔(秒)</p> 
     * @return SmtpMaxFrequency <p>最短发信间隔(秒)</p>
     */
    public Long getSmtpMaxFrequency() {
        return this.SmtpMaxFrequency;
    }

    /**
     * Set <p>最短发信间隔(秒)</p>
     * @param SmtpMaxFrequency <p>最短发信间隔(秒)</p>
     */
    public void setSmtpMaxFrequency(Long SmtpMaxFrequency) {
        this.SmtpMaxFrequency = SmtpMaxFrequency;
    }

    /**
     * Get <p>SMTP密码(敏感)</p> 
     * @return SmtpPass <p>SMTP密码(敏感)</p>
     */
    public String getSmtpPass() {
        return this.SmtpPass;
    }

    /**
     * Set <p>SMTP密码(敏感)</p>
     * @param SmtpPass <p>SMTP密码(敏感)</p>
     */
    public void setSmtpPass(String SmtpPass) {
        this.SmtpPass = SmtpPass;
    }

    /**
     * Get <p>SMTP端口</p> 
     * @return SmtpPort <p>SMTP端口</p>
     */
    public Long getSmtpPort() {
        return this.SmtpPort;
    }

    /**
     * Set <p>SMTP端口</p>
     * @param SmtpPort <p>SMTP端口</p>
     */
    public void setSmtpPort(Long SmtpPort) {
        this.SmtpPort = SmtpPort;
    }

    /**
     * Get <p>发件人名称</p> 
     * @return SmtpSenderName <p>发件人名称</p>
     */
    public String getSmtpSenderName() {
        return this.SmtpSenderName;
    }

    /**
     * Set <p>发件人名称</p>
     * @param SmtpSenderName <p>发件人名称</p>
     */
    public void setSmtpSenderName(String SmtpSenderName) {
        this.SmtpSenderName = SmtpSenderName;
    }

    /**
     * Get <p>SMTP用户</p> 
     * @return SmtpUser <p>SMTP用户</p>
     */
    public String getSmtpUser() {
        return this.SmtpUser;
    }

    /**
     * Set <p>SMTP用户</p>
     * @param SmtpUser <p>SMTP用户</p>
     */
    public void setSmtpUser(String SmtpUser) {
        this.SmtpUser = SmtpUser;
    }

    /**
     * Get <p>重定向白名单(CSV)</p> 
     * @return UriAllowList <p>重定向白名单(CSV)</p>
     */
    public String getUriAllowList() {
        return this.UriAllowList;
    }

    /**
     * Set <p>重定向白名单(CSV)</p>
     * @param UriAllowList <p>重定向白名单(CSV)</p>
     */
    public void setUriAllowList(String UriAllowList) {
        this.UriAllowList = UriAllowList;
    }

    /**
     * Get <p>更新时需要输入当前密码</p> 
     * @return SecurityUpdatePwdCurrentPwd <p>更新时需要输入当前密码</p>
     */
    public Boolean getSecurityUpdatePwdCurrentPwd() {
        return this.SecurityUpdatePwdCurrentPwd;
    }

    /**
     * Set <p>更新时需要输入当前密码</p>
     * @param SecurityUpdatePwdCurrentPwd <p>更新时需要输入当前密码</p>
     */
    public void setSecurityUpdatePwdCurrentPwd(Boolean SecurityUpdatePwdCurrentPwd) {
        this.SecurityUpdatePwdCurrentPwd = SecurityUpdatePwdCurrentPwd;
    }

    /**
     * Get <p>允许没有电子邮件地址的用户使用</p> 
     * @return ExternalAppleEmailOptional <p>允许没有电子邮件地址的用户使用</p>
     */
    public Boolean getExternalAppleEmailOptional() {
        return this.ExternalAppleEmailOptional;
    }

    /**
     * Set <p>允许没有电子邮件地址的用户使用</p>
     * @param ExternalAppleEmailOptional <p>允许没有电子邮件地址的用户使用</p>
     */
    public void setExternalAppleEmailOptional(Boolean ExternalAppleEmailOptional) {
        this.ExternalAppleEmailOptional = ExternalAppleEmailOptional;
    }

    /**
     * Get <p>测试OTP有效期截止时间</p> 
     * @return SmsTestOtpValidUntil <p>测试OTP有效期截止时间</p>
     */
    public String getSmsTestOtpValidUntil() {
        return this.SmsTestOtpValidUntil;
    }

    /**
     * Set <p>测试OTP有效期截止时间</p>
     * @param SmsTestOtpValidUntil <p>测试OTP有效期截止时间</p>
     */
    public void setSmsTestOtpValidUntil(String SmsTestOtpValidUntil) {
        this.SmsTestOtpValidUntil = SmsTestOtpValidUntil;
    }

    /**
     * Get <p>BYO短信授权方式(secret_key=自填密钥,默认;assume_role=CAM策略授权,仅腾讯云,发送时按envID取STS临时凭证,无需托管密钥)</p> 
     * @return SmsBYOAuthType <p>BYO短信授权方式(secret_key=自填密钥,默认;assume_role=CAM策略授权,仅腾讯云,发送时按envID取STS临时凭证,无需托管密钥)</p>
     */
    public String getSmsBYOAuthType() {
        return this.SmsBYOAuthType;
    }

    /**
     * Set <p>BYO短信授权方式(secret_key=自填密钥,默认;assume_role=CAM策略授权,仅腾讯云,发送时按envID取STS临时凭证,无需托管密钥)</p>
     * @param SmsBYOAuthType <p>BYO短信授权方式(secret_key=自填密钥,默认;assume_role=CAM策略授权,仅腾讯云,发送时按envID取STS临时凭证,无需托管密钥)</p>
     */
    public void setSmsBYOAuthType(String SmsBYOAuthType) {
        this.SmsBYOAuthType = SmsBYOAuthType;
    }

    /**
     * Get <p>BYO短信 SecretId(阿里云为AccessKey ID;auth_type=secret_key时必填,明文存储可回显)</p> 
     * @return SmsBYOSecretId <p>BYO短信 SecretId(阿里云为AccessKey ID;auth_type=secret_key时必填,明文存储可回显)</p>
     */
    public String getSmsBYOSecretId() {
        return this.SmsBYOSecretId;
    }

    /**
     * Set <p>BYO短信 SecretId(阿里云为AccessKey ID;auth_type=secret_key时必填,明文存储可回显)</p>
     * @param SmsBYOSecretId <p>BYO短信 SecretId(阿里云为AccessKey ID;auth_type=secret_key时必填,明文存储可回显)</p>
     */
    public void setSmsBYOSecretId(String SmsBYOSecretId) {
        this.SmsBYOSecretId = SmsBYOSecretId;
    }

    /**
     * Get <p>BYO短信 SecretKey(阿里云为AccessKey Secret;敏感,加密落库,回读掩码)</p> 
     * @return SmsBYOSecretKey <p>BYO短信 SecretKey(阿里云为AccessKey Secret;敏感,加密落库,回读掩码)</p>
     */
    public String getSmsBYOSecretKey() {
        return this.SmsBYOSecretKey;
    }

    /**
     * Set <p>BYO短信 SecretKey(阿里云为AccessKey Secret;敏感,加密落库,回读掩码)</p>
     * @param SmsBYOSecretKey <p>BYO短信 SecretKey(阿里云为AccessKey Secret;敏感,加密落库,回读掩码)</p>
     */
    public void setSmsBYOSecretKey(String SmsBYOSecretKey) {
        this.SmsBYOSecretKey = SmsBYOSecretKey;
    }

    /**
     * Get <p>BYO短信凭据keyID(凭据管理服务托管密钥的引用,与自填密钥二选一)</p> 
     * @return SmsBYOCredentialKeyId <p>BYO短信凭据keyID(凭据管理服务托管密钥的引用,与自填密钥二选一)</p>
     */
    public String getSmsBYOCredentialKeyId() {
        return this.SmsBYOCredentialKeyId;
    }

    /**
     * Set <p>BYO短信凭据keyID(凭据管理服务托管密钥的引用,与自填密钥二选一)</p>
     * @param SmsBYOCredentialKeyId <p>BYO短信凭据keyID(凭据管理服务托管密钥的引用,与自填密钥二选一)</p>
     */
    public void setSmsBYOCredentialKeyId(String SmsBYOCredentialKeyId) {
        this.SmsBYOCredentialKeyId = SmsBYOCredentialKeyId;
    }

    /**
     * Get <p>腾讯云短信 SDK AppId(仅腾讯云;阿里云无需填写)</p> 
     * @return SmsBYOSdkAppId <p>腾讯云短信 SDK AppId(仅腾讯云;阿里云无需填写)</p>
     */
    public String getSmsBYOSdkAppId() {
        return this.SmsBYOSdkAppId;
    }

    /**
     * Set <p>腾讯云短信 SDK AppId(仅腾讯云;阿里云无需填写)</p>
     * @param SmsBYOSdkAppId <p>腾讯云短信 SDK AppId(仅腾讯云;阿里云无需填写)</p>
     */
    public void setSmsBYOSdkAppId(String SmsBYOSdkAppId) {
        this.SmsBYOSdkAppId = SmsBYOSdkAppId;
    }

    /**
     * Get <p>短信签名(腾讯云/阿里云通用)</p> 
     * @return SmsBYOSignName <p>短信签名(腾讯云/阿里云通用)</p>
     */
    public String getSmsBYOSignName() {
        return this.SmsBYOSignName;
    }

    /**
     * Set <p>短信签名(腾讯云/阿里云通用)</p>
     * @param SmsBYOSignName <p>短信签名(腾讯云/阿里云通用)</p>
     */
    public void setSmsBYOSignName(String SmsBYOSignName) {
        this.SmsBYOSignName = SmsBYOSignName;
    }

    /**
     * Get <p>短信模板ID(阿里云填模板CODE;模板变量固定为${code})</p> 
     * @return SmsBYOTemplateId <p>短信模板ID(阿里云填模板CODE;模板变量固定为${code})</p>
     */
    public String getSmsBYOTemplateId() {
        return this.SmsBYOTemplateId;
    }

    /**
     * Set <p>短信模板ID(阿里云填模板CODE;模板变量固定为${code})</p>
     * @param SmsBYOTemplateId <p>短信模板ID(阿里云填模板CODE;模板变量固定为${code})</p>
     */
    public void setSmsBYOTemplateId(String SmsBYOTemplateId) {
        this.SmsBYOTemplateId = SmsBYOTemplateId;
    }

    /**
     * Get <p>短信SenderId(可选,仅腾讯云国际/港澳台短信,国内必须为空)</p> 
     * @return SmsBYOSenderId <p>短信SenderId(可选,仅腾讯云国际/港澳台短信,国内必须为空)</p>
     */
    public String getSmsBYOSenderId() {
        return this.SmsBYOSenderId;
    }

    /**
     * Set <p>短信SenderId(可选,仅腾讯云国际/港澳台短信,国内必须为空)</p>
     * @param SmsBYOSenderId <p>短信SenderId(可选,仅腾讯云国际/港澳台短信,国内必须为空)</p>
     */
    public void setSmsBYOSenderId(String SmsBYOSenderId) {
        this.SmsBYOSenderId = SmsBYOSenderId;
    }

    /**
     * Get <p>当短信自定义模板含多个占位符时，平台只负责生成验证码值，其余占位符由调用方在此提供。  无需提供验证码对应的占位的值，验证码由云开发平台侧生成。 如果是命名占位的服务商的短信模板，这里的参数按照需要对应的占位的key和value，会按照对应的key和value在发送短信时，填充到模板中。 如果是序号占位的服务商的短信模板，这里的参数不需要key, 只需要填写对应的value, 会按照填写的顺序依次填充到模板中。</p><p>参数格式：必须是json类型的字符串</p> 
     * @return SmsBYOTemplateExtendParam <p>当短信自定义模板含多个占位符时，平台只负责生成验证码值，其余占位符由调用方在此提供。  无需提供验证码对应的占位的值，验证码由云开发平台侧生成。 如果是命名占位的服务商的短信模板，这里的参数按照需要对应的占位的key和value，会按照对应的key和value在发送短信时，填充到模板中。 如果是序号占位的服务商的短信模板，这里的参数不需要key, 只需要填写对应的value, 会按照填写的顺序依次填充到模板中。</p><p>参数格式：必须是json类型的字符串</p>
     */
    public String getSmsBYOTemplateExtendParam() {
        return this.SmsBYOTemplateExtendParam;
    }

    /**
     * Set <p>当短信自定义模板含多个占位符时，平台只负责生成验证码值，其余占位符由调用方在此提供。  无需提供验证码对应的占位的值，验证码由云开发平台侧生成。 如果是命名占位的服务商的短信模板，这里的参数按照需要对应的占位的key和value，会按照对应的key和value在发送短信时，填充到模板中。 如果是序号占位的服务商的短信模板，这里的参数不需要key, 只需要填写对应的value, 会按照填写的顺序依次填充到模板中。</p><p>参数格式：必须是json类型的字符串</p>
     * @param SmsBYOTemplateExtendParam <p>当短信自定义模板含多个占位符时，平台只负责生成验证码值，其余占位符由调用方在此提供。  无需提供验证码对应的占位的值，验证码由云开发平台侧生成。 如果是命名占位的服务商的短信模板，这里的参数按照需要对应的占位的key和value，会按照对应的key和value在发送短信时，填充到模板中。 如果是序号占位的服务商的短信模板，这里的参数不需要key, 只需要填写对应的value, 会按照填写的顺序依次填充到模板中。</p><p>参数格式：必须是json类型的字符串</p>
     */
    public void setSmsBYOTemplateExtendParam(String SmsBYOTemplateExtendParam) {
        this.SmsBYOTemplateExtendParam = SmsBYOTemplateExtendParam;
    }

    /**
     * Get <p>短信验证码发送通道类型。</p><p>枚举值：</p><ul><li>template： 自定义短信模板配置，需要配置对应的短信服务商使用<br>腾讯云 · 凭据管理服务托管（keyID(云开发平台-扩展功能-授权管理界面获取， 如果不填会默认创建一个key) + ak/sk）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;secret_key&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;,<br>  &quot;SmsBYOCredentialKeyId&quot;: &quot;smsLoginKey_tencent_cn&quot;,<br>  &quot;SmsBYOSecretId&quot;: &quot;AKID-xxx&quot;,<br>  &quot;SmsBYOSecretKey&quot;: &quot;sk-xxx&quot;<br>}<br>腾讯云 · CAM 策略授权（仅限同一个uin账号下）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;assume_role&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;<br>}</li><li>function： 使用云函数作为短信发送通道，需配合 CloudFunction 参数使用</li></ul> 
     * @return SmsBYOType <p>短信验证码发送通道类型。</p><p>枚举值：</p><ul><li>template： 自定义短信模板配置，需要配置对应的短信服务商使用<br>腾讯云 · 凭据管理服务托管（keyID(云开发平台-扩展功能-授权管理界面获取， 如果不填会默认创建一个key) + ak/sk）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;secret_key&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;,<br>  &quot;SmsBYOCredentialKeyId&quot;: &quot;smsLoginKey_tencent_cn&quot;,<br>  &quot;SmsBYOSecretId&quot;: &quot;AKID-xxx&quot;,<br>  &quot;SmsBYOSecretKey&quot;: &quot;sk-xxx&quot;<br>}<br>腾讯云 · CAM 策略授权（仅限同一个uin账号下）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;assume_role&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;<br>}</li><li>function： 使用云函数作为短信发送通道，需配合 CloudFunction 参数使用</li></ul>
     */
    public String getSmsBYOType() {
        return this.SmsBYOType;
    }

    /**
     * Set <p>短信验证码发送通道类型。</p><p>枚举值：</p><ul><li>template： 自定义短信模板配置，需要配置对应的短信服务商使用<br>腾讯云 · 凭据管理服务托管（keyID(云开发平台-扩展功能-授权管理界面获取， 如果不填会默认创建一个key) + ak/sk）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;secret_key&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;,<br>  &quot;SmsBYOCredentialKeyId&quot;: &quot;smsLoginKey_tencent_cn&quot;,<br>  &quot;SmsBYOSecretId&quot;: &quot;AKID-xxx&quot;,<br>  &quot;SmsBYOSecretKey&quot;: &quot;sk-xxx&quot;<br>}<br>腾讯云 · CAM 策略授权（仅限同一个uin账号下）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;assume_role&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;<br>}</li><li>function： 使用云函数作为短信发送通道，需配合 CloudFunction 参数使用</li></ul>
     * @param SmsBYOType <p>短信验证码发送通道类型。</p><p>枚举值：</p><ul><li>template： 自定义短信模板配置，需要配置对应的短信服务商使用<br>腾讯云 · 凭据管理服务托管（keyID(云开发平台-扩展功能-授权管理界面获取， 如果不填会默认创建一个key) + ak/sk）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;secret_key&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;,<br>  &quot;SmsBYOCredentialKeyId&quot;: &quot;smsLoginKey_tencent_cn&quot;,<br>  &quot;SmsBYOSecretId&quot;: &quot;AKID-xxx&quot;,<br>  &quot;SmsBYOSecretKey&quot;: &quot;sk-xxx&quot;<br>}<br>腾讯云 · CAM 策略授权（仅限同一个uin账号下）<br>&quot;Config&quot;: {<br>  &quot;SmsBYOType&quot;: &quot;template&quot;,<br>  &quot;SmsProvider&quot;: &quot;tencent&quot;,<br>  &quot;SmsBYOAuthType&quot;: &quot;assume_role&quot;,<br>  &quot;SmsBYOSdkAppId&quot;: &quot;1400000000&quot;,<br>  &quot;SmsBYOSignName&quot;: &quot;签名&quot;,<br>  &quot;SmsBYOTemplateId&quot;: &quot;123456&quot;<br>}</li><li>function： 使用云函数作为短信发送通道，需配合 CloudFunction 参数使用</li></ul>
     */
    public void setSmsBYOType(String SmsBYOType) {
        this.SmsBYOType = SmsBYOType;
    }

    /**
     * Get <p>发送验证码的云函数名，当前仅支持 SendVerificationCode。</p><p>函数入参：</p><ul><li>Mobile：字符串（手机号，连续 E.164 格式，如 +8613800000000）</li><li>VerificationCode：字符串（验证码，如 123456）</li></ul><p>函数返回值：</p><ul><li>ErrorCode：int（0 表示成功，非 0 表示失败）</li><li>ErrorMessage：字符串（ErrorCode 非 0 时返回错误信息）</li></ul> 
     * @return SmsBYOFunctionName <p>发送验证码的云函数名，当前仅支持 SendVerificationCode。</p><p>函数入参：</p><ul><li>Mobile：字符串（手机号，连续 E.164 格式，如 +8613800000000）</li><li>VerificationCode：字符串（验证码，如 123456）</li></ul><p>函数返回值：</p><ul><li>ErrorCode：int（0 表示成功，非 0 表示失败）</li><li>ErrorMessage：字符串（ErrorCode 非 0 时返回错误信息）</li></ul>
     */
    public String getSmsBYOFunctionName() {
        return this.SmsBYOFunctionName;
    }

    /**
     * Set <p>发送验证码的云函数名，当前仅支持 SendVerificationCode。</p><p>函数入参：</p><ul><li>Mobile：字符串（手机号，连续 E.164 格式，如 +8613800000000）</li><li>VerificationCode：字符串（验证码，如 123456）</li></ul><p>函数返回值：</p><ul><li>ErrorCode：int（0 表示成功，非 0 表示失败）</li><li>ErrorMessage：字符串（ErrorCode 非 0 时返回错误信息）</li></ul>
     * @param SmsBYOFunctionName <p>发送验证码的云函数名，当前仅支持 SendVerificationCode。</p><p>函数入参：</p><ul><li>Mobile：字符串（手机号，连续 E.164 格式，如 +8613800000000）</li><li>VerificationCode：字符串（验证码，如 123456）</li></ul><p>函数返回值：</p><ul><li>ErrorCode：int（0 表示成功，非 0 表示失败）</li><li>ErrorMessage：字符串（ErrorCode 非 0 时返回错误信息）</li></ul>
     */
    public void setSmsBYOFunctionName(String SmsBYOFunctionName) {
        this.SmsBYOFunctionName = SmsBYOFunctionName;
    }

    /**
     * Get <p>Google 登录总开关。默认 false。关闭后 /authorize?provider=google 与 signInWithIdToken（google issuer）均不可用</p> 
     * @return ExternalGoogleEnabled <p>Google 登录总开关。默认 false。关闭后 /authorize?provider=google 与 signInWithIdToken（google issuer）均不可用</p>
     */
    public Boolean getExternalGoogleEnabled() {
        return this.ExternalGoogleEnabled;
    }

    /**
     * Set <p>Google 登录总开关。默认 false。关闭后 /authorize?provider=google 与 signInWithIdToken（google issuer）均不可用</p>
     * @param ExternalGoogleEnabled <p>Google 登录总开关。默认 false。关闭后 /authorize?provider=google 与 signInWithIdToken（google issuer）均不可用</p>
     */
    public void setExternalGoogleEnabled(Boolean ExternalGoogleEnabled) {
        this.ExternalGoogleEnabled = ExternalGoogleEnabled;
    }

    /**
     * Get <p>Google Cloud Console 创建的 OAuth Client ID（通常是 xxx.apps.googleusercontent.com）。</p> 
     * @return ExternalGoogleClientId <p>Google Cloud Console 创建的 OAuth Client ID（通常是 xxx.apps.googleusercontent.com）。</p>
     */
    public String getExternalGoogleClientId() {
        return this.ExternalGoogleClientId;
    }

    /**
     * Set <p>Google Cloud Console 创建的 OAuth Client ID（通常是 xxx.apps.googleusercontent.com）。</p>
     * @param ExternalGoogleClientId <p>Google Cloud Console 创建的 OAuth Client ID（通常是 xxx.apps.googleusercontent.com）。</p>
     */
    public void setExternalGoogleClientId(String ExternalGoogleClientId) {
        this.ExternalGoogleClientId = ExternalGoogleClientId;
    }

    /**
     * Get <p>Google Client Id对应的Client Secret（GOCSPX- 前缀）。</p> 
     * @return ExternalGoogleSecret <p>Google Client Id对应的Client Secret（GOCSPX- 前缀）。</p>
     */
    public String getExternalGoogleSecret() {
        return this.ExternalGoogleSecret;
    }

    /**
     * Set <p>Google Client Id对应的Client Secret（GOCSPX- 前缀）。</p>
     * @param ExternalGoogleSecret <p>Google Client Id对应的Client Secret（GOCSPX- 前缀）。</p>
     */
    public void setExternalGoogleSecret(String ExternalGoogleSecret) {
        this.ExternalGoogleSecret = ExternalGoogleSecret;
    }

    /**
     * Get <p>Google附加的Client ID。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Web / iOS / Android 在 Google Cloud Console 是三个独立 OAuth Client，client_id 各不相同。原生端用 Google SDK 登录拿到的 id_token，其 aud 是平台自己的 client_id，不是 Web 端的。不配则报 Unacceptable audience in id_token。</p> 
     * @return ExternalGoogleAdditionalClientIds <p>Google附加的Client ID。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Web / iOS / Android 在 Google Cloud Console 是三个独立 OAuth Client，client_id 各不相同。原生端用 Google SDK 登录拿到的 id_token，其 aud 是平台自己的 client_id，不是 Web 端的。不配则报 Unacceptable audience in id_token。</p>
     */
    public String getExternalGoogleAdditionalClientIds() {
        return this.ExternalGoogleAdditionalClientIds;
    }

    /**
     * Set <p>Google附加的Client ID。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Web / iOS / Android 在 Google Cloud Console 是三个独立 OAuth Client，client_id 各不相同。原生端用 Google SDK 登录拿到的 id_token，其 aud 是平台自己的 client_id，不是 Web 端的。不配则报 Unacceptable audience in id_token。</p>
     * @param ExternalGoogleAdditionalClientIds <p>Google附加的Client ID。<br>在主 Client ID 之外，追加该 provider 可接受的其他 Client ID，用于 id_token 的 aud 校验白名单。仅 grant_type=id_token 登录（原生 SDK 登录）；授权码流程只用主 Client ID。<br>使用场景：<br>Web / iOS / Android 在 Google Cloud Console 是三个独立 OAuth Client，client_id 各不相同。原生端用 Google SDK 登录拿到的 id_token，其 aud 是平台自己的 client_id，不是 Web 端的。不配则报 Unacceptable audience in id_token。</p>
     */
    public void setExternalGoogleAdditionalClientIds(String ExternalGoogleAdditionalClientIds) {
        this.ExternalGoogleAdditionalClientIds = ExternalGoogleAdditionalClientIds;
    }

    /**
     * Get <p>Google跳过 OIDC id_token 的 nonce 校验。默认 false。仅当第三方端自身不回传 nonce 时才开，开启会削弱重放防护，生产不建议</p> 
     * @return ExternalGoogleSkipNonceCheck <p>Google跳过 OIDC id_token 的 nonce 校验。默认 false。仅当第三方端自身不回传 nonce 时才开，开启会削弱重放防护，生产不建议</p>
     */
    public Boolean getExternalGoogleSkipNonceCheck() {
        return this.ExternalGoogleSkipNonceCheck;
    }

    /**
     * Set <p>Google跳过 OIDC id_token 的 nonce 校验。默认 false。仅当第三方端自身不回传 nonce 时才开，开启会削弱重放防护，生产不建议</p>
     * @param ExternalGoogleSkipNonceCheck <p>Google跳过 OIDC id_token 的 nonce 校验。默认 false。仅当第三方端自身不回传 nonce 时才开，开启会削弱重放防护，生产不建议</p>
     */
    public void setExternalGoogleSkipNonceCheck(Boolean ExternalGoogleSkipNonceCheck) {
        this.ExternalGoogleSkipNonceCheck = ExternalGoogleSkipNonceCheck;
    }

    public AuthConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AuthConfig(AuthConfig source) {
        if (source.CustomOauthEnabled != null) {
            this.CustomOauthEnabled = new Boolean(source.CustomOauthEnabled);
        }
        if (source.DisableSignup != null) {
            this.DisableSignup = new Boolean(source.DisableSignup);
        }
        if (source.ExternalAnonymousUsersEnabled != null) {
            this.ExternalAnonymousUsersEnabled = new Boolean(source.ExternalAnonymousUsersEnabled);
        }
        if (source.ExternalAppleAdditionalClientIds != null) {
            this.ExternalAppleAdditionalClientIds = new String(source.ExternalAppleAdditionalClientIds);
        }
        if (source.ExternalAppleClientId != null) {
            this.ExternalAppleClientId = new String(source.ExternalAppleClientId);
        }
        if (source.ExternalAppleEnabled != null) {
            this.ExternalAppleEnabled = new Boolean(source.ExternalAppleEnabled);
        }
        if (source.ExternalAppleSecret != null) {
            this.ExternalAppleSecret = new String(source.ExternalAppleSecret);
        }
        if (source.ExternalEmailEnabled != null) {
            this.ExternalEmailEnabled = new Boolean(source.ExternalEmailEnabled);
        }
        if (source.ExternalEmailMagicLinkEnabled != null) {
            this.ExternalEmailMagicLinkEnabled = new Boolean(source.ExternalEmailMagicLinkEnabled);
        }
        if (source.ExternalGithubClientId != null) {
            this.ExternalGithubClientId = new String(source.ExternalGithubClientId);
        }
        if (source.ExternalGithubEnabled != null) {
            this.ExternalGithubEnabled = new Boolean(source.ExternalGithubEnabled);
        }
        if (source.ExternalGithubSecret != null) {
            this.ExternalGithubSecret = new String(source.ExternalGithubSecret);
        }
        if (source.ExternalPhoneEnabled != null) {
            this.ExternalPhoneEnabled = new Boolean(source.ExternalPhoneEnabled);
        }
        if (source.ExternalRedirectUrl != null) {
            this.ExternalRedirectUrl = new String(source.ExternalRedirectUrl);
        }
        if (source.JwtExp != null) {
            this.JwtExp = new Long(source.JwtExp);
        }
        if (source.MailerAllowUnverifiedEmailSignIns != null) {
            this.MailerAllowUnverifiedEmailSignIns = new Boolean(source.MailerAllowUnverifiedEmailSignIns);
        }
        if (source.MailerAUTOCONFIRM != null) {
            this.MailerAUTOCONFIRM = new Boolean(source.MailerAUTOCONFIRM);
        }
        if (source.MailerOtpExp != null) {
            this.MailerOtpExp = new Long(source.MailerOtpExp);
        }
        if (source.MailerOtpLength != null) {
            this.MailerOtpLength = new Long(source.MailerOtpLength);
        }
        if (source.MailerSecureEmailChangeEnabled != null) {
            this.MailerSecureEmailChangeEnabled = new Boolean(source.MailerSecureEmailChangeEnabled);
        }
        if (source.MailerSubjectsConfirmation != null) {
            this.MailerSubjectsConfirmation = new String(source.MailerSubjectsConfirmation);
        }
        if (source.MailerSubjectsEmailChange != null) {
            this.MailerSubjectsEmailChange = new String(source.MailerSubjectsEmailChange);
        }
        if (source.MailerSubjectsInvite != null) {
            this.MailerSubjectsInvite = new String(source.MailerSubjectsInvite);
        }
        if (source.MailerSubjectsMagicLink != null) {
            this.MailerSubjectsMagicLink = new String(source.MailerSubjectsMagicLink);
        }
        if (source.MailerSubjectsREAUTHENTICATION != null) {
            this.MailerSubjectsREAUTHENTICATION = new String(source.MailerSubjectsREAUTHENTICATION);
        }
        if (source.MailerSubjectsRecovery != null) {
            this.MailerSubjectsRecovery = new String(source.MailerSubjectsRecovery);
        }
        if (source.MailerSubjectsPasswordChangedNotification != null) {
            this.MailerSubjectsPasswordChangedNotification = new String(source.MailerSubjectsPasswordChangedNotification);
        }
        if (source.MailerSubjectsEmailChangedNotification != null) {
            this.MailerSubjectsEmailChangedNotification = new String(source.MailerSubjectsEmailChangedNotification);
        }
        if (source.MailerSubjectsPhoneChangedNotification != null) {
            this.MailerSubjectsPhoneChangedNotification = new String(source.MailerSubjectsPhoneChangedNotification);
        }
        if (source.MailerSubjectsIdentityLinkedNotification != null) {
            this.MailerSubjectsIdentityLinkedNotification = new String(source.MailerSubjectsIdentityLinkedNotification);
        }
        if (source.MailerSubjectsIdentityUnLinkedNotification != null) {
            this.MailerSubjectsIdentityUnLinkedNotification = new String(source.MailerSubjectsIdentityUnLinkedNotification);
        }
        if (source.MailerSubjectsMfaFactorEnrolledNotification != null) {
            this.MailerSubjectsMfaFactorEnrolledNotification = new String(source.MailerSubjectsMfaFactorEnrolledNotification);
        }
        if (source.MailerSubjectsMfaFactorUnEnrolledNotification != null) {
            this.MailerSubjectsMfaFactorUnEnrolledNotification = new String(source.MailerSubjectsMfaFactorUnEnrolledNotification);
        }
        if (source.MailerTemplatesConfirmationContent != null) {
            this.MailerTemplatesConfirmationContent = new String(source.MailerTemplatesConfirmationContent);
        }
        if (source.MailerTemplatesEmailChangeContent != null) {
            this.MailerTemplatesEmailChangeContent = new String(source.MailerTemplatesEmailChangeContent);
        }
        if (source.MailerTemplatesInviteContent != null) {
            this.MailerTemplatesInviteContent = new String(source.MailerTemplatesInviteContent);
        }
        if (source.MailerTemplatesMagicLinkContent != null) {
            this.MailerTemplatesMagicLinkContent = new String(source.MailerTemplatesMagicLinkContent);
        }
        if (source.MailerTemplatesREAUTHENTICATIONContent != null) {
            this.MailerTemplatesREAUTHENTICATIONContent = new String(source.MailerTemplatesREAUTHENTICATIONContent);
        }
        if (source.MailerTemplatesRecoveryContent != null) {
            this.MailerTemplatesRecoveryContent = new String(source.MailerTemplatesRecoveryContent);
        }
        if (source.MailerTemplatesPasswordChangedNotificationContent != null) {
            this.MailerTemplatesPasswordChangedNotificationContent = new String(source.MailerTemplatesPasswordChangedNotificationContent);
        }
        if (source.MailerTemplatesEmailChangedNotificationContent != null) {
            this.MailerTemplatesEmailChangedNotificationContent = new String(source.MailerTemplatesEmailChangedNotificationContent);
        }
        if (source.MailerTemplatesPhoneChangedNotificationContent != null) {
            this.MailerTemplatesPhoneChangedNotificationContent = new String(source.MailerTemplatesPhoneChangedNotificationContent);
        }
        if (source.MailerTemplatesIdentityLinkedNotificationContent != null) {
            this.MailerTemplatesIdentityLinkedNotificationContent = new String(source.MailerTemplatesIdentityLinkedNotificationContent);
        }
        if (source.MailerTemplatesIdentityUnLinkedNotificationContent != null) {
            this.MailerTemplatesIdentityUnLinkedNotificationContent = new String(source.MailerTemplatesIdentityUnLinkedNotificationContent);
        }
        if (source.MailerTemplatesMfaFactorEnrolledNotificationContent != null) {
            this.MailerTemplatesMfaFactorEnrolledNotificationContent = new String(source.MailerTemplatesMfaFactorEnrolledNotificationContent);
        }
        if (source.MailerTemplatesMfaFactorUnEnrolledNotificationContent != null) {
            this.MailerTemplatesMfaFactorUnEnrolledNotificationContent = new String(source.MailerTemplatesMfaFactorUnEnrolledNotificationContent);
        }
        if (source.MailerNotificationsPasswordChangedEnabled != null) {
            this.MailerNotificationsPasswordChangedEnabled = new Boolean(source.MailerNotificationsPasswordChangedEnabled);
        }
        if (source.MailerNotificationsEmailChangedEnabled != null) {
            this.MailerNotificationsEmailChangedEnabled = new Boolean(source.MailerNotificationsEmailChangedEnabled);
        }
        if (source.MailerNotificationsPhoneChangedEnabled != null) {
            this.MailerNotificationsPhoneChangedEnabled = new Boolean(source.MailerNotificationsPhoneChangedEnabled);
        }
        if (source.MailerNotificationsIdentityLinkedEnabled != null) {
            this.MailerNotificationsIdentityLinkedEnabled = new Boolean(source.MailerNotificationsIdentityLinkedEnabled);
        }
        if (source.MailerNotificationsIdentityUnLinkedEnabled != null) {
            this.MailerNotificationsIdentityUnLinkedEnabled = new Boolean(source.MailerNotificationsIdentityUnLinkedEnabled);
        }
        if (source.MailerNotificationsMfaFactorEnrolledEnabled != null) {
            this.MailerNotificationsMfaFactorEnrolledEnabled = new Boolean(source.MailerNotificationsMfaFactorEnrolledEnabled);
        }
        if (source.MailerNotificationsMfaFactorUnEnrolledEnabled != null) {
            this.MailerNotificationsMfaFactorUnEnrolledEnabled = new Boolean(source.MailerNotificationsMfaFactorUnEnrolledEnabled);
        }
        if (source.MailerUrlPathsConfirmation != null) {
            this.MailerUrlPathsConfirmation = new String(source.MailerUrlPathsConfirmation);
        }
        if (source.MailerUrlPathsEmailChange != null) {
            this.MailerUrlPathsEmailChange = new String(source.MailerUrlPathsEmailChange);
        }
        if (source.MailerUrlPathsInvite != null) {
            this.MailerUrlPathsInvite = new String(source.MailerUrlPathsInvite);
        }
        if (source.MailerUrlPathsRecovery != null) {
            this.MailerUrlPathsRecovery = new String(source.MailerUrlPathsRecovery);
        }
        if (source.PasswordMinLength != null) {
            this.PasswordMinLength = new Long(source.PasswordMinLength);
        }
        if (source.PasswordRequiredCharacters != null) {
            this.PasswordRequiredCharacters = new String(source.PasswordRequiredCharacters);
        }
        if (source.RateLimitAnonymousUsers != null) {
            this.RateLimitAnonymousUsers = new Long(source.RateLimitAnonymousUsers);
        }
        if (source.RateLimitEmailSent != null) {
            this.RateLimitEmailSent = new Long(source.RateLimitEmailSent);
        }
        if (source.RateLimitOtp != null) {
            this.RateLimitOtp = new Long(source.RateLimitOtp);
        }
        if (source.RateLimitSmsSent != null) {
            this.RateLimitSmsSent = new Long(source.RateLimitSmsSent);
        }
        if (source.RateLimitTokenRefresh != null) {
            this.RateLimitTokenRefresh = new Long(source.RateLimitTokenRefresh);
        }
        if (source.RateLimitVerify != null) {
            this.RateLimitVerify = new Long(source.RateLimitVerify);
        }
        if (source.SamlAllowEncryptedAssertions != null) {
            this.SamlAllowEncryptedAssertions = new Boolean(source.SamlAllowEncryptedAssertions);
        }
        if (source.SamlEnabled != null) {
            this.SamlEnabled = new Boolean(source.SamlEnabled);
        }
        if (source.SamlExternalUrl != null) {
            this.SamlExternalUrl = new String(source.SamlExternalUrl);
        }
        if (source.SecurityCaptchaEnabled != null) {
            this.SecurityCaptchaEnabled = new Boolean(source.SecurityCaptchaEnabled);
        }
        if (source.SecurityCaptchaProvider != null) {
            this.SecurityCaptchaProvider = new String(source.SecurityCaptchaProvider);
        }
        if (source.SecurityCaptchaSecret != null) {
            this.SecurityCaptchaSecret = new String(source.SecurityCaptchaSecret);
        }
        if (source.SecurityManualLinkingEnabled != null) {
            this.SecurityManualLinkingEnabled = new Boolean(source.SecurityManualLinkingEnabled);
        }
        if (source.SecurityRefreshTokenReuseInterval != null) {
            this.SecurityRefreshTokenReuseInterval = new Long(source.SecurityRefreshTokenReuseInterval);
        }
        if (source.SecurityUpdatePwdReAuth != null) {
            this.SecurityUpdatePwdReAuth = new Boolean(source.SecurityUpdatePwdReAuth);
        }
        if (source.SiteUrl != null) {
            this.SiteUrl = new String(source.SiteUrl);
        }
        if (source.SmsAUTOCONFIRM != null) {
            this.SmsAUTOCONFIRM = new Boolean(source.SmsAUTOCONFIRM);
        }
        if (source.SmsMaxFrequency != null) {
            this.SmsMaxFrequency = new Long(source.SmsMaxFrequency);
        }
        if (source.SmsOtpExp != null) {
            this.SmsOtpExp = new Long(source.SmsOtpExp);
        }
        if (source.SmsOtpLength != null) {
            this.SmsOtpLength = new Long(source.SmsOtpLength);
        }
        if (source.SmsProvider != null) {
            this.SmsProvider = new String(source.SmsProvider);
        }
        if (source.SmsTestOtp != null) {
            this.SmsTestOtp = new String(source.SmsTestOtp);
        }
        if (source.SmtpAdminEmail != null) {
            this.SmtpAdminEmail = new String(source.SmtpAdminEmail);
        }
        if (source.SmtpHeaders != null) {
            this.SmtpHeaders = new String(source.SmtpHeaders);
        }
        if (source.SmtpHost != null) {
            this.SmtpHost = new String(source.SmtpHost);
        }
        if (source.SmtpLoggingEnabled != null) {
            this.SmtpLoggingEnabled = new Boolean(source.SmtpLoggingEnabled);
        }
        if (source.SmtpMaxFrequency != null) {
            this.SmtpMaxFrequency = new Long(source.SmtpMaxFrequency);
        }
        if (source.SmtpPass != null) {
            this.SmtpPass = new String(source.SmtpPass);
        }
        if (source.SmtpPort != null) {
            this.SmtpPort = new Long(source.SmtpPort);
        }
        if (source.SmtpSenderName != null) {
            this.SmtpSenderName = new String(source.SmtpSenderName);
        }
        if (source.SmtpUser != null) {
            this.SmtpUser = new String(source.SmtpUser);
        }
        if (source.UriAllowList != null) {
            this.UriAllowList = new String(source.UriAllowList);
        }
        if (source.SecurityUpdatePwdCurrentPwd != null) {
            this.SecurityUpdatePwdCurrentPwd = new Boolean(source.SecurityUpdatePwdCurrentPwd);
        }
        if (source.ExternalAppleEmailOptional != null) {
            this.ExternalAppleEmailOptional = new Boolean(source.ExternalAppleEmailOptional);
        }
        if (source.SmsTestOtpValidUntil != null) {
            this.SmsTestOtpValidUntil = new String(source.SmsTestOtpValidUntil);
        }
        if (source.SmsBYOAuthType != null) {
            this.SmsBYOAuthType = new String(source.SmsBYOAuthType);
        }
        if (source.SmsBYOSecretId != null) {
            this.SmsBYOSecretId = new String(source.SmsBYOSecretId);
        }
        if (source.SmsBYOSecretKey != null) {
            this.SmsBYOSecretKey = new String(source.SmsBYOSecretKey);
        }
        if (source.SmsBYOCredentialKeyId != null) {
            this.SmsBYOCredentialKeyId = new String(source.SmsBYOCredentialKeyId);
        }
        if (source.SmsBYOSdkAppId != null) {
            this.SmsBYOSdkAppId = new String(source.SmsBYOSdkAppId);
        }
        if (source.SmsBYOSignName != null) {
            this.SmsBYOSignName = new String(source.SmsBYOSignName);
        }
        if (source.SmsBYOTemplateId != null) {
            this.SmsBYOTemplateId = new String(source.SmsBYOTemplateId);
        }
        if (source.SmsBYOSenderId != null) {
            this.SmsBYOSenderId = new String(source.SmsBYOSenderId);
        }
        if (source.SmsBYOTemplateExtendParam != null) {
            this.SmsBYOTemplateExtendParam = new String(source.SmsBYOTemplateExtendParam);
        }
        if (source.SmsBYOType != null) {
            this.SmsBYOType = new String(source.SmsBYOType);
        }
        if (source.SmsBYOFunctionName != null) {
            this.SmsBYOFunctionName = new String(source.SmsBYOFunctionName);
        }
        if (source.ExternalGoogleEnabled != null) {
            this.ExternalGoogleEnabled = new Boolean(source.ExternalGoogleEnabled);
        }
        if (source.ExternalGoogleClientId != null) {
            this.ExternalGoogleClientId = new String(source.ExternalGoogleClientId);
        }
        if (source.ExternalGoogleSecret != null) {
            this.ExternalGoogleSecret = new String(source.ExternalGoogleSecret);
        }
        if (source.ExternalGoogleAdditionalClientIds != null) {
            this.ExternalGoogleAdditionalClientIds = new String(source.ExternalGoogleAdditionalClientIds);
        }
        if (source.ExternalGoogleSkipNonceCheck != null) {
            this.ExternalGoogleSkipNonceCheck = new Boolean(source.ExternalGoogleSkipNonceCheck);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CustomOauthEnabled", this.CustomOauthEnabled);
        this.setParamSimple(map, prefix + "DisableSignup", this.DisableSignup);
        this.setParamSimple(map, prefix + "ExternalAnonymousUsersEnabled", this.ExternalAnonymousUsersEnabled);
        this.setParamSimple(map, prefix + "ExternalAppleAdditionalClientIds", this.ExternalAppleAdditionalClientIds);
        this.setParamSimple(map, prefix + "ExternalAppleClientId", this.ExternalAppleClientId);
        this.setParamSimple(map, prefix + "ExternalAppleEnabled", this.ExternalAppleEnabled);
        this.setParamSimple(map, prefix + "ExternalAppleSecret", this.ExternalAppleSecret);
        this.setParamSimple(map, prefix + "ExternalEmailEnabled", this.ExternalEmailEnabled);
        this.setParamSimple(map, prefix + "ExternalEmailMagicLinkEnabled", this.ExternalEmailMagicLinkEnabled);
        this.setParamSimple(map, prefix + "ExternalGithubClientId", this.ExternalGithubClientId);
        this.setParamSimple(map, prefix + "ExternalGithubEnabled", this.ExternalGithubEnabled);
        this.setParamSimple(map, prefix + "ExternalGithubSecret", this.ExternalGithubSecret);
        this.setParamSimple(map, prefix + "ExternalPhoneEnabled", this.ExternalPhoneEnabled);
        this.setParamSimple(map, prefix + "ExternalRedirectUrl", this.ExternalRedirectUrl);
        this.setParamSimple(map, prefix + "JwtExp", this.JwtExp);
        this.setParamSimple(map, prefix + "MailerAllowUnverifiedEmailSignIns", this.MailerAllowUnverifiedEmailSignIns);
        this.setParamSimple(map, prefix + "MailerAUTOCONFIRM", this.MailerAUTOCONFIRM);
        this.setParamSimple(map, prefix + "MailerOtpExp", this.MailerOtpExp);
        this.setParamSimple(map, prefix + "MailerOtpLength", this.MailerOtpLength);
        this.setParamSimple(map, prefix + "MailerSecureEmailChangeEnabled", this.MailerSecureEmailChangeEnabled);
        this.setParamSimple(map, prefix + "MailerSubjectsConfirmation", this.MailerSubjectsConfirmation);
        this.setParamSimple(map, prefix + "MailerSubjectsEmailChange", this.MailerSubjectsEmailChange);
        this.setParamSimple(map, prefix + "MailerSubjectsInvite", this.MailerSubjectsInvite);
        this.setParamSimple(map, prefix + "MailerSubjectsMagicLink", this.MailerSubjectsMagicLink);
        this.setParamSimple(map, prefix + "MailerSubjectsREAUTHENTICATION", this.MailerSubjectsREAUTHENTICATION);
        this.setParamSimple(map, prefix + "MailerSubjectsRecovery", this.MailerSubjectsRecovery);
        this.setParamSimple(map, prefix + "MailerSubjectsPasswordChangedNotification", this.MailerSubjectsPasswordChangedNotification);
        this.setParamSimple(map, prefix + "MailerSubjectsEmailChangedNotification", this.MailerSubjectsEmailChangedNotification);
        this.setParamSimple(map, prefix + "MailerSubjectsPhoneChangedNotification", this.MailerSubjectsPhoneChangedNotification);
        this.setParamSimple(map, prefix + "MailerSubjectsIdentityLinkedNotification", this.MailerSubjectsIdentityLinkedNotification);
        this.setParamSimple(map, prefix + "MailerSubjectsIdentityUnLinkedNotification", this.MailerSubjectsIdentityUnLinkedNotification);
        this.setParamSimple(map, prefix + "MailerSubjectsMfaFactorEnrolledNotification", this.MailerSubjectsMfaFactorEnrolledNotification);
        this.setParamSimple(map, prefix + "MailerSubjectsMfaFactorUnEnrolledNotification", this.MailerSubjectsMfaFactorUnEnrolledNotification);
        this.setParamSimple(map, prefix + "MailerTemplatesConfirmationContent", this.MailerTemplatesConfirmationContent);
        this.setParamSimple(map, prefix + "MailerTemplatesEmailChangeContent", this.MailerTemplatesEmailChangeContent);
        this.setParamSimple(map, prefix + "MailerTemplatesInviteContent", this.MailerTemplatesInviteContent);
        this.setParamSimple(map, prefix + "MailerTemplatesMagicLinkContent", this.MailerTemplatesMagicLinkContent);
        this.setParamSimple(map, prefix + "MailerTemplatesREAUTHENTICATIONContent", this.MailerTemplatesREAUTHENTICATIONContent);
        this.setParamSimple(map, prefix + "MailerTemplatesRecoveryContent", this.MailerTemplatesRecoveryContent);
        this.setParamSimple(map, prefix + "MailerTemplatesPasswordChangedNotificationContent", this.MailerTemplatesPasswordChangedNotificationContent);
        this.setParamSimple(map, prefix + "MailerTemplatesEmailChangedNotificationContent", this.MailerTemplatesEmailChangedNotificationContent);
        this.setParamSimple(map, prefix + "MailerTemplatesPhoneChangedNotificationContent", this.MailerTemplatesPhoneChangedNotificationContent);
        this.setParamSimple(map, prefix + "MailerTemplatesIdentityLinkedNotificationContent", this.MailerTemplatesIdentityLinkedNotificationContent);
        this.setParamSimple(map, prefix + "MailerTemplatesIdentityUnLinkedNotificationContent", this.MailerTemplatesIdentityUnLinkedNotificationContent);
        this.setParamSimple(map, prefix + "MailerTemplatesMfaFactorEnrolledNotificationContent", this.MailerTemplatesMfaFactorEnrolledNotificationContent);
        this.setParamSimple(map, prefix + "MailerTemplatesMfaFactorUnEnrolledNotificationContent", this.MailerTemplatesMfaFactorUnEnrolledNotificationContent);
        this.setParamSimple(map, prefix + "MailerNotificationsPasswordChangedEnabled", this.MailerNotificationsPasswordChangedEnabled);
        this.setParamSimple(map, prefix + "MailerNotificationsEmailChangedEnabled", this.MailerNotificationsEmailChangedEnabled);
        this.setParamSimple(map, prefix + "MailerNotificationsPhoneChangedEnabled", this.MailerNotificationsPhoneChangedEnabled);
        this.setParamSimple(map, prefix + "MailerNotificationsIdentityLinkedEnabled", this.MailerNotificationsIdentityLinkedEnabled);
        this.setParamSimple(map, prefix + "MailerNotificationsIdentityUnLinkedEnabled", this.MailerNotificationsIdentityUnLinkedEnabled);
        this.setParamSimple(map, prefix + "MailerNotificationsMfaFactorEnrolledEnabled", this.MailerNotificationsMfaFactorEnrolledEnabled);
        this.setParamSimple(map, prefix + "MailerNotificationsMfaFactorUnEnrolledEnabled", this.MailerNotificationsMfaFactorUnEnrolledEnabled);
        this.setParamSimple(map, prefix + "MailerUrlPathsConfirmation", this.MailerUrlPathsConfirmation);
        this.setParamSimple(map, prefix + "MailerUrlPathsEmailChange", this.MailerUrlPathsEmailChange);
        this.setParamSimple(map, prefix + "MailerUrlPathsInvite", this.MailerUrlPathsInvite);
        this.setParamSimple(map, prefix + "MailerUrlPathsRecovery", this.MailerUrlPathsRecovery);
        this.setParamSimple(map, prefix + "PasswordMinLength", this.PasswordMinLength);
        this.setParamSimple(map, prefix + "PasswordRequiredCharacters", this.PasswordRequiredCharacters);
        this.setParamSimple(map, prefix + "RateLimitAnonymousUsers", this.RateLimitAnonymousUsers);
        this.setParamSimple(map, prefix + "RateLimitEmailSent", this.RateLimitEmailSent);
        this.setParamSimple(map, prefix + "RateLimitOtp", this.RateLimitOtp);
        this.setParamSimple(map, prefix + "RateLimitSmsSent", this.RateLimitSmsSent);
        this.setParamSimple(map, prefix + "RateLimitTokenRefresh", this.RateLimitTokenRefresh);
        this.setParamSimple(map, prefix + "RateLimitVerify", this.RateLimitVerify);
        this.setParamSimple(map, prefix + "SamlAllowEncryptedAssertions", this.SamlAllowEncryptedAssertions);
        this.setParamSimple(map, prefix + "SamlEnabled", this.SamlEnabled);
        this.setParamSimple(map, prefix + "SamlExternalUrl", this.SamlExternalUrl);
        this.setParamSimple(map, prefix + "SecurityCaptchaEnabled", this.SecurityCaptchaEnabled);
        this.setParamSimple(map, prefix + "SecurityCaptchaProvider", this.SecurityCaptchaProvider);
        this.setParamSimple(map, prefix + "SecurityCaptchaSecret", this.SecurityCaptchaSecret);
        this.setParamSimple(map, prefix + "SecurityManualLinkingEnabled", this.SecurityManualLinkingEnabled);
        this.setParamSimple(map, prefix + "SecurityRefreshTokenReuseInterval", this.SecurityRefreshTokenReuseInterval);
        this.setParamSimple(map, prefix + "SecurityUpdatePwdReAuth", this.SecurityUpdatePwdReAuth);
        this.setParamSimple(map, prefix + "SiteUrl", this.SiteUrl);
        this.setParamSimple(map, prefix + "SmsAUTOCONFIRM", this.SmsAUTOCONFIRM);
        this.setParamSimple(map, prefix + "SmsMaxFrequency", this.SmsMaxFrequency);
        this.setParamSimple(map, prefix + "SmsOtpExp", this.SmsOtpExp);
        this.setParamSimple(map, prefix + "SmsOtpLength", this.SmsOtpLength);
        this.setParamSimple(map, prefix + "SmsProvider", this.SmsProvider);
        this.setParamSimple(map, prefix + "SmsTestOtp", this.SmsTestOtp);
        this.setParamSimple(map, prefix + "SmtpAdminEmail", this.SmtpAdminEmail);
        this.setParamSimple(map, prefix + "SmtpHeaders", this.SmtpHeaders);
        this.setParamSimple(map, prefix + "SmtpHost", this.SmtpHost);
        this.setParamSimple(map, prefix + "SmtpLoggingEnabled", this.SmtpLoggingEnabled);
        this.setParamSimple(map, prefix + "SmtpMaxFrequency", this.SmtpMaxFrequency);
        this.setParamSimple(map, prefix + "SmtpPass", this.SmtpPass);
        this.setParamSimple(map, prefix + "SmtpPort", this.SmtpPort);
        this.setParamSimple(map, prefix + "SmtpSenderName", this.SmtpSenderName);
        this.setParamSimple(map, prefix + "SmtpUser", this.SmtpUser);
        this.setParamSimple(map, prefix + "UriAllowList", this.UriAllowList);
        this.setParamSimple(map, prefix + "SecurityUpdatePwdCurrentPwd", this.SecurityUpdatePwdCurrentPwd);
        this.setParamSimple(map, prefix + "ExternalAppleEmailOptional", this.ExternalAppleEmailOptional);
        this.setParamSimple(map, prefix + "SmsTestOtpValidUntil", this.SmsTestOtpValidUntil);
        this.setParamSimple(map, prefix + "SmsBYOAuthType", this.SmsBYOAuthType);
        this.setParamSimple(map, prefix + "SmsBYOSecretId", this.SmsBYOSecretId);
        this.setParamSimple(map, prefix + "SmsBYOSecretKey", this.SmsBYOSecretKey);
        this.setParamSimple(map, prefix + "SmsBYOCredentialKeyId", this.SmsBYOCredentialKeyId);
        this.setParamSimple(map, prefix + "SmsBYOSdkAppId", this.SmsBYOSdkAppId);
        this.setParamSimple(map, prefix + "SmsBYOSignName", this.SmsBYOSignName);
        this.setParamSimple(map, prefix + "SmsBYOTemplateId", this.SmsBYOTemplateId);
        this.setParamSimple(map, prefix + "SmsBYOSenderId", this.SmsBYOSenderId);
        this.setParamSimple(map, prefix + "SmsBYOTemplateExtendParam", this.SmsBYOTemplateExtendParam);
        this.setParamSimple(map, prefix + "SmsBYOType", this.SmsBYOType);
        this.setParamSimple(map, prefix + "SmsBYOFunctionName", this.SmsBYOFunctionName);
        this.setParamSimple(map, prefix + "ExternalGoogleEnabled", this.ExternalGoogleEnabled);
        this.setParamSimple(map, prefix + "ExternalGoogleClientId", this.ExternalGoogleClientId);
        this.setParamSimple(map, prefix + "ExternalGoogleSecret", this.ExternalGoogleSecret);
        this.setParamSimple(map, prefix + "ExternalGoogleAdditionalClientIds", this.ExternalGoogleAdditionalClientIds);
        this.setParamSimple(map, prefix + "ExternalGoogleSkipNonceCheck", this.ExternalGoogleSkipNonceCheck);

    }
}

