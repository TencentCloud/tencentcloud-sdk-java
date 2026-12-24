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
package com.tencentcloudapi.tcb.v20180608;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.tcb.v20180608.models.*;

public class TcbClient extends AbstractClient{
    private static String endpoint = "tcb.tencentcloudapi.com";
    private static String service = "tcb";
    private static String version = "2018-06-08";

    public TcbClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public TcbClient(Credential credential, String region, ClientProfile profile) {
        super(TcbClient.endpoint, TcbClient.version, credential, region, profile);
    }

    /**
     *添加身份认证源。在指定云开发环境下创建一个新的身份认证源，支持 OAuth 2.0、OIDC、SAML 2.0 等标准协议，以及自定义登录和邮箱登录等多种认证方式。
创建时需指定身份源协议类型（ProviderType）并配置对应的协议连接参数（Config）。若身份源 ID 已存在将返回错误。
限制：一个环境最大可允许加入20个认证源。
     * @param req AddProviderRequest
     * @return AddProviderResponse
     * @throws TencentCloudSDKException
     */
    public AddProviderResponse AddProvider(AddProviderRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddProvider", AddProviderResponse.class);
    }

    /**
     *从环境池里立即取出1个环境
     * @param req AllocateEnvRequest
     * @return AllocateEnvResponse
     * @throws TencentCloudSDKException
     */
    public AllocateEnvResponse AllocateEnv(AllocateEnvRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AllocateEnv", AllocateEnvResponse.class);
    }

    /**
     *白名单接口，申请Tcb角色临时凭证
     * @param req AssumeRoleForAllocatedEnvRequest
     * @return AssumeRoleForAllocatedEnvResponse
     * @throws TencentCloudSDKException
     */
    public AssumeRoleForAllocatedEnvResponse AssumeRoleForAllocatedEnv(AssumeRoleForAllocatedEnvRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AssumeRoleForAllocatedEnv", AssumeRoleForAllocatedEnvResponse.class);
    }

    /**
     *绑定自定义CLS日志主题

**绑定自定义 CLS 日志主题需调用腾讯云 CLS「[DescribeTopics](https://cloud.tencent.com/document/api/614/56454)」接口，按传入的 `Region` 拉取用户日志主题列表，仅筛选 `AssumerName` 为空的自有主题，并将其 `LogsetId`、`TopicId` 分别回填为绑定参数 `ClsLogsetId`、`ClsTopicId`（地域取请求参数 `Region` 作为 `ClsRegion`）。**
     * @param req BindClsRequest
     * @return BindClsResponse
     * @throws TencentCloudSDKException
     */
    public BindClsResponse BindCls(BindClsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BindCls", BindClsResponse.class);
    }

    /**
     *为云存储绑定外部云存储源。
将一个用户自有的 COS桶 作为外部存储源绑定到指定云开发环境的云存储。绑定后，该环境的云存储文件操作将指向此桶，通过 BasePath 路径前缀实现与其他环境的数据隔离。
每个环境仅允许绑定 1 个外部云存储源。
     * @param req BindStorageSourceRequest
     * @return BindStorageSourceResponse
     * @throws TencentCloudSDKException
     */
    public BindStorageSourceResponse BindStorageSource(BindStorageSourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BindStorageSource", BindStorageSourceResponse.class);
    }

    /**
     *检查是否开通Tcb服务
     * @param req CheckTcbServiceRequest
     * @return CheckTcbServiceResponse
     * @throws TencentCloudSDKException
     */
    public CheckTcbServiceResponse CheckTcbService(CheckTcbServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CheckTcbService", CheckTcbServiceResponse.class);
    }

    /**
     *创建 AI 模型配置分组。云开发标准版及以上套餐才可使用

支持自定义类型（custom）：用户自行提供模型服务地址（baseUrl）和访问密钥，分组名可自由命名，适用于接入第三方或自建模型服务。

注意：内置类型（builtin）分组由云开发平台统一创建和管理，不支持通过此接口创建。如需修改内置分组的模型列表或启用状态，请使用 [UpdateAIModel](https://cloud.tencent.com/document/product/876/131316) 接口。

创建成功后，可通过 [DescribeAIModels](https://cloud.tencent.com/document/product/876/131318) 接口查询分组信息，并在云开发 AI+ 功能中使用所配置的模型。
     * @param req CreateAIModelRequest
     * @return CreateAIModelResponse
     * @throws TencentCloudSDKException
     */
    public CreateAIModelResponse CreateAIModel(CreateAIModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAIModel", CreateAIModelResponse.class);
    }

    /**
     *创建云开发平台的API Key。在指定云开发环境下创建一个 API Key 访问凭证。支持两种类型：api_key（服务端管理员访问凭证，以管理员身份签发，可设置有效期，不设置有效期则永不过期，单个环境最多创建 5 个）和 publish_key（前端匿名访问凭证，固定有效期，每个环境仅保留一个）。创建成功后将返回 API Key 明文 Token，该值仅在创建时返回一次，请妥善保存。需要管理员权限。
权限范围与注意事项：
 - api_key 是以"管理员身份"签发的访问凭证，持有该 Token 即拥有腾讯云云开发数据流（含数据库、云函数、云存储、托管等）资源的完整访问与操作权限。该凭证不区分子资源粒度，一旦泄露等同于环境管理员权限被泄露，请按"高敏感凭证"管理： 仅用于服务端调用、严禁下发到前端/客户端、严禁写入代码仓库或日志、定期轮换并回收闲置凭证。
 - 在为子账号 / 协作者 / RAM 子用户授权该接口权限时，须先评估该子账号是否有资格获得该环境的管理员级数据流权限，能创建 api_key ≈ 能拥有环境管理员权限。
     * @param req CreateApiKeyRequest
     * @return CreateApiKeyResponse
     * @throws TencentCloudSDKException
     */
    public CreateApiKeyResponse CreateApiKey(CreateApiKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateApiKey", CreateApiKeyResponse.class);
    }

    /**
     *增加安全域名。
云开发会校验网页应用请求的来源域名，您需要将来源域名加入到WEB安全域名列表中。
可以通过接口 [DescribeAuthDomains](https://cloud.tencent.com/document/product/876/42151) 获取当前已绑定生效的安全域名。

注意⚠️
  安全域名绑定成功之后，需要几分钟时间逐步生效。
     * @param req CreateAuthDomainRequest
     * @return CreateAuthDomainResponse
     * @throws TencentCloudSDKException
     */
    public CreateAuthDomainResponse CreateAuthDomain(CreateAuthDomainRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAuthDomain", CreateAuthDomainResponse.class);
    }

    /**
     *[身份认证v4](https://docs.cloudbase.net/authentication-v4/introduce)-创建认证用户
     * @param req CreateAuthUserRequest
     * @return CreateAuthUserResponse
     * @throws TencentCloudSDKException
     */
    public CreateAuthUserResponse CreateAuthUser(CreateAuthUserRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAuthUser", CreateAuthUserResponse.class);
    }

    /**
     *创建云开发产品计费订单，用于以下几种场景：
1. 购买云开发环境
2. 续费云开发环境
3. 变更云开发环境套餐
4. 购买云开发资源包
5. 购买云开发大促包

该接口支持下单并支付(CreateAndPay=true时)，此时会自动在腾讯云账户中扣除余额（余额不足会下单失败）。
该接口支持自动扣除代金券（AutoVoucher=true时），符合条件的代金券会被自动扣除。
     * @param req CreateBillDealRequest
     * @return CreateBillDealResponse
     * @throws TencentCloudSDKException
     */
    public CreateBillDealResponse CreateBillDeal(CreateBillDealRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateBillDeal", CreateBillDealResponse.class);
    }

    /**
     *创建云应用
     * @param req CreateCloudAppRequest
     * @return CreateCloudAppResponse
     * @throws TencentCloudSDKException
     */
    public CreateCloudAppResponse CreateCloudApp(CreateCloudAppRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCloudApp", CreateCloudAppResponse.class);
    }

    /**
     *[身份认证v4](https://docs.cloudbase.net/authentication-v4/introduce)-创建自定义OAuth2/OIDC Provider(需先打开CustomOauthEnabled)。
注：微信小程序、微信公众号、微信开放平台、钉钉和飞书的身份源使用AuthV3版本的[添加第三方身份源](https://cloud.tencent.com/document/api/876/129357)接口来创建。
     * @param req CreateCustomAuthProviderRequest
     * @return CreateCustomAuthProviderResponse
     * @throws TencentCloudSDKException
     */
    public CreateCustomAuthProviderResponse CreateCustomAuthProvider(CreateCustomAuthProviderRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCustomAuthProvider", CreateCustomAuthProviderResponse.class);
    }

    /**
     *创建自定义登录密钥。在指定云开发环境下生成一对 RSA 1024 位非对称密钥对，系统仅存储公钥，私钥仅在创建时返回一次且不可恢复，请妥善保存。创建新密钥后，该环境下原有未设置过期时间的旧密钥将被自动标记为 2 小时后过期，请确保客户端及时更新密钥配置。
返回的 KeyID 和 PrivateKey 需与环境 ID 一起组装为 JSON 配置文件，供客户端 Admin SDK 初始化时使用，文件格式如下：
{
  "private_key_id": "<返回的 KeyID>",
  "private_key": "<返回的 PrivateKey>",
  "env_id": "<请求时传入的 EnvId>"
}
     * @param req CreateCustomLoginKeyRequest
     * @return CreateCustomLoginKeyResponse
     * @throws TencentCloudSDKException
     */
    public CreateCustomLoginKeyResponse CreateCustomLoginKey(CreateCustomLoginKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCustomLoginKey", CreateCustomLoginKeyResponse.class);
    }

    /**
     *本接口用于购买云开发环境。
该接口会自动下单并支付，会在腾讯云账户中扣除余额（余额不足会下单失败）。
该接口支持自动扣除代金券（AutoVoucher=true时），符合条件的代金券会被自动扣除。
环境下单成功之后会返回EnvId。EnvId是全局唯一表示。
环境发货是异步行为，后续可以通过接口 [DescribeEnvs ](https://cloud.tencent.com/document/product/876/34820) 查询环境状态和各项资源信息；通过 [DescribeBillingInfo](https://cloud.tencent.com/document/product/876/94390) 查询环境套餐信息，包括 到期时间、当前套餐等。
     * @param req CreateEnvRequest
     * @return CreateEnvResponse
     * @throws TencentCloudSDKException
     */
    public CreateEnvResponse CreateEnv(CreateEnvRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateEnv", CreateEnvResponse.class);
    }

    /**
     ***创建环境日志资源**

环境开通后，若用户需要开启检索日志功能，需调用此接口进行日志资源的开通。

> **注意**：日志资源的开通为**异步操作**，接口调用成功后并不代表日志资源已立即可用。

**如何确认日志开通状态：**

可通过 [DescribeEnvs](https://cloud.tencent.com/document/product/876/34820) 接口轮询查询日志开通结果，建议每 5 秒轮询一次，最长等待 5 分钟。在返回的数据结构 [EnvInfo](https://cloud.tencent.com/document/api/876/34822#EnvInfo) 中，检查 `LogServices` 字段下 `LogServiceInfo` 是否包含有效的日志主题（Topic）等相关信息，以此判断日志资源是否已成功开通：

- **已开通**：`LogServiceInfo` 中存在日志主题 ID 等有效信息
- **未开通 / 开通中**：`LogServiceInfo` 为空或相关字段缺失
     * @param req CreateEnvResourceRequest
     * @return CreateEnvResourceResponse
     * @throws TencentCloudSDKException
     */
    public CreateEnvResourceResponse CreateEnvResource(CreateEnvResourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateEnvResource", CreateEnvResourceResponse.class);
    }

    /**
     *创建云函数
     * @param req CreateFunctionRequest
     * @return CreateFunctionResponse
     * @throws TencentCloudSDKException
     */
    public CreateFunctionResponse CreateFunction(CreateFunctionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateFunction", CreateFunctionResponse.class);
    }

    /**
     *本接口CreateHTTPServiceRoute用于创建HTTP访问服务路由。如果不传Domain.Routes，仅创建域名信息。首次创建域名后需要调用DescribeHTTPServiceRoute查询域名状态，如果状态是PROCESSING，需要轮询查询域名状态直到SUCCESS或者FAIL。如果状态是FAIL，可以删除后重新创建。创建成功后域名可能无法访问，原因是异步下发的路由，可通过http或者https探测路由是否下发，如果http访问返回404或者https访问握手失败，可等待一会再试，直到访问正常。此外HTTP访问服务提供了默认域名，通过DescribeHTTPServiceRoute接口可直接获取默认域名。
     * @param req CreateHTTPServiceRouteRequest
     * @return CreateHTTPServiceRouteResponse
     * @throws TencentCloudSDKException
     */
    public CreateHTTPServiceRouteResponse CreateHTTPServiceRoute(CreateHTTPServiceRouteRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateHTTPServiceRoute", CreateHTTPServiceRouteResponse.class);
    }

    /**
     *创建托管域名
     * @param req CreateHostingDomainRequest
     * @return CreateHostingDomainResponse
     * @throws TencentCloudSDKException
     */
    public CreateHostingDomainResponse CreateHostingDomain(CreateHostingDomainRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateHostingDomain", CreateHostingDomainResponse.class);
    }

    /**
     *本接口（CreateMySQL）用于开通Mysql型数据库。

开通后，可通过 [DescribeCreateMySQLResult ](https://cloud.tencent.com/document/api/876/128185) 查询开通结果，Mysql开通成功后，可通过接口设置数据库账号相关功能包括但不限于【创建账号、删除账号、查询可授权权限列表、查询账号已有权限、修改主机、修改配置、修改账号库表权限】、集群操作相关【查询集群参数、修改集群参数】，连接设置相关【关闭外网、开通外网、查询集群信息】，备份回档相关【创建手动回档、删除手动回档、修改自动备份配置信息、查询备份文件列表、集群回档、查询任务列表、获取table列表、获取集群数据库列表、查询备份下载地址】，相关功能接口文档：[TDSQL-C MySQL API文档](https://cloud.tencent.com/document/product/1003/48106)，可以通过 [RunSql](https://cloud.tencent.com/document/api/876/127880) 接口来执行 sql 命令，比如创建表格、插入数据、删除表格等 sql 命令。
     * @param req CreateMySQLRequest
     * @return CreateMySQLResponse
     * @throws TencentCloudSDKException
     */
    public CreateMySQLResponse CreateMySQL(CreateMySQLRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateMySQL", CreateMySQLResponse.class);
    }

    /**
     *用户在购买平台版套餐后，可调用此接口创建平台版套餐环境，将产生一个平台版套餐环境。
     * @param req CreatePlatformEnvRequest
     * @return CreatePlatformEnvResponse
     * @throws TencentCloudSDKException
     */
    public CreatePlatformEnvResponse CreatePlatformEnv(CreatePlatformEnvRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreatePlatformEnv", CreatePlatformEnvResponse.class);
    }

    /**
     *本接口CreateHTTPServiceRoute用于创建平台版HTTP访问服务路由。如果不传Domain.Routes，仅创建域名信息。首次创建域名后需要调用DescribeHTTPServiceRoute查询域名状态，如果状态是PROCESSING，需要轮询查询域名状态直到SUCCESS或者FAIL。如果状态是FAIL，可以删除后重新创建。创建成功后域名可能无法访问，原因是异步下发的路由，可通过http或者https探测路由是否下发，如果http访问返回404或者https访问握手失败，可等待一会再试，直到访问正常。此外HTTP访问服务提供了默认域名，通过DescribeHTTPServiceRoute接口可直接获取默认域名。
     * @param req CreatePlatformHTTPServiceRouteRequest
     * @return CreatePlatformHTTPServiceRouteResponse
     * @throws TencentCloudSDKException
     */
    public CreatePlatformHTTPServiceRouteResponse CreatePlatformHTTPServiceRoute(CreatePlatformHTTPServiceRouteRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreatePlatformHTTPServiceRoute", CreatePlatformHTTPServiceRouteResponse.class);
    }

    /**
     *创建静态托管资源，包括COS和CDN，异步任务创建，查看创建结果需要根据DescribeStaticStore接口来查看
     * @param req CreateStaticStoreRequest
     * @return CreateStaticStoreResponse
     * @throws TencentCloudSDKException
     */
    public CreateStaticStoreResponse CreateStaticStore(CreateStaticStoreRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateStaticStore", CreateStaticStoreResponse.class);
    }

    /**
     *本接口(CreateTable)用于创建文档型数据库表，支持创建capped类型集合，暂时不支持分片表。
     * @param req CreateTableRequest
     * @return CreateTableResponse
     * @throws TencentCloudSDKException
     */
    public CreateTableResponse CreateTable(CreateTableRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateTable", CreateTableResponse.class);
    }

    /**
     *创建tcb用户
     * @param req CreateUserRequest
     * @return CreateUserResponse
     * @throws TencentCloudSDKException
     */
    public CreateUserResponse CreateUser(CreateUserRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateUser", CreateUserResponse.class);
    }

    /**
     *删除 AI 模型配置分组，支持批量删除。内置分组无法删除。分组删除后，该分组下的所有模型配置将同步移除，针对该分组模型的请求将会失败，请在删除前确认业务侧已停止对该分组的调用。

注意：
此操作不可逆，删除后数据无法恢复，请谨慎操作。

删除前建议通过 [DescribeAIModelList]() 接口确认分组当前状态。
     * @param req DeleteAIModelRequest
     * @return DeleteAIModelResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAIModelResponse DeleteAIModel(DeleteAIModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAIModel", DeleteAIModelResponse.class);
    }

    /**
     *删除指定云开发环境下的某个 API Key 服务端访问凭证。删除后，该 API Key 对应的 Token 将被吊销，已使用该 Key 发起的请求将失败。该操作具有幂等性，若指定的 API Key 不存在则直接返回成功。需要管理员权限。
     * @param req DeleteApiKeyRequest
     * @return DeleteApiKeyResponse
     * @throws TencentCloudSDKException
     */
    public DeleteApiKeyResponse DeleteApiKey(DeleteApiKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteApiKey", DeleteApiKeyResponse.class);
    }

    /**
     *删除合法域名。
云开发会校验网页应用请求的来源域名，您需要将来源域名加入到WEB安全域名列表中。
可以通过接口 [DescribeAuthDomains](https://cloud.tencent.com/document/product/876/42151) 获取当前已绑定生效的安全域名，将对应安全域名的id填入Domainlds中

注意⚠️
安全域名被删除之后，可能会引起跨域问题，请谨慎操作。
     * @param req DeleteAuthDomainRequest
     * @return DeleteAuthDomainResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAuthDomainResponse DeleteAuthDomain(DeleteAuthDomainRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAuthDomain", DeleteAuthDomainResponse.class);
    }

    /**
     *[身份认证v4](https://docs.cloudbase.net/authentication-v4/introduce)-删除认证用户，支持批量Id及软删除
     * @param req DeleteAuthUserRequest
     * @return DeleteAuthUserResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAuthUserResponse DeleteAuthUser(DeleteAuthUserRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAuthUser", DeleteAuthUserResponse.class);
    }

    /**
     *删除云应用服务
     * @param req DeleteCloudAppRequest
     * @return DeleteCloudAppResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudAppResponse DeleteCloudApp(DeleteCloudAppRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudApp", DeleteCloudAppResponse.class);
    }

    /**
     *删除云应用服务版本
     * @param req DeleteCloudAppVersionRequest
     * @return DeleteCloudAppVersionResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCloudAppVersionResponse DeleteCloudAppVersion(DeleteCloudAppVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCloudAppVersion", DeleteCloudAppVersionResponse.class);
    }

    /**
     *[身份认证v4](https://docs.cloudbase.net/authentication-v4/introduce)-删除指定自定义OAuth Provider。
注：微信小程序、微信公众号、微信开放平台、钉钉和飞书的身份源使用AuthV3版本的[删除第三方身份源](https://cloud.tencent.com/document/api/876/129356)接口来删除。
     * @param req DeleteCustomAuthProviderRequest
     * @return DeleteCustomAuthProviderResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCustomAuthProviderResponse DeleteCustomAuthProvider(DeleteCustomAuthProviderRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCustomAuthProvider", DeleteCustomAuthProviderResponse.class);
    }

    /**
     *删除云函数。

删除指定环境下的云函数。调用接口后，若通过 GetFunction 接口查询不到该函数，则表示删除成功。
     * @param req DeleteFunctionRequest
     * @return DeleteFunctionResponse
     * @throws TencentCloudSDKException
     */
    public DeleteFunctionResponse DeleteFunction(DeleteFunctionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteFunction", DeleteFunctionResponse.class);
    }

    /**
     *本接口DeleteHTTPServiceRoute用于删除HTTP访问服务域名或者路由。可批量删除多条path路由、删除域名及所有path路由，如果Paths字段为空则删除域名及所有path路由，如果Paths不为空则仅删除path路由。
     * @param req DeleteHTTPServiceRouteRequest
     * @return DeleteHTTPServiceRouteResponse
     * @throws TencentCloudSDKException
     */
    public DeleteHTTPServiceRouteResponse DeleteHTTPServiceRoute(DeleteHTTPServiceRouteRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteHTTPServiceRoute", DeleteHTTPServiceRouteResponse.class);
    }

    /**
     *本接口DeleteHTTPServiceRoute用于删除平台版HTTP访问服务域名或者路由。可批量删除多条path路由、删除域名及所有path路由，如果Paths字段为空则删除域名及所有path路由，如果Paths不为空则仅删除path路由。
     * @param req DeletePlatformHTTPServiceRouteRequest
     * @return DeletePlatformHTTPServiceRouteResponse
     * @throws TencentCloudSDKException
     */
    public DeletePlatformHTTPServiceRouteResponse DeletePlatformHTTPServiceRoute(DeletePlatformHTTPServiceRouteRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeletePlatformHTTPServiceRoute", DeletePlatformHTTPServiceRouteResponse.class);
    }

    /**
     *删除认证源
     * @param req DeleteProviderRequest
     * @return DeleteProviderResponse
     * @throws TencentCloudSDKException
     */
    public DeleteProviderResponse DeleteProvider(DeleteProviderRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteProvider", DeleteProviderResponse.class);
    }

    /**
     *本接口(DeleteTable)用于删除文档型数据库表，删除表后表中数据将会被删除且无法恢复，请谨慎操作。

接口入参中的 Tag 为文档型数据库的实例 Id，可以通过 [DescribeEnvs](https://cloud.tencent.com/document/api/876/34820) 接口返回的 EnvList[0].Databases[0].InstanceId 获取。
     * @param req DeleteTableRequest
     * @return DeleteTableResponse
     * @throws TencentCloudSDKException
     */
    public DeleteTableResponse DeleteTable(DeleteTableRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteTable", DeleteTableResponse.class);
    }

    /**
     *删除tcb用户
     * @param req DeleteUsersRequest
     * @return DeleteUsersResponse
     * @throws TencentCloudSDKException
     */
    public DeleteUsersResponse DeleteUsers(DeleteUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteUsers", DeleteUsersResponse.class);
    }

    /**
     *查询指定云开发环境下已配置的 AI 模型分组列表。返回结果包含该环境下所有类型的模型分组（自定义类型 custom、内置类型 builtin），以及各分组下的模型列表、服务地址、启用状态等配置信息。

通常在以下场景中使用：

控制台展示：在云开发控制台 AI+ 功能 → 模型管理页面，展示当前环境已配置的模型分组列表。

模型管理：在调用 [UpdateAIModel]() 或 [DeleteAIModel]() 接口前，通过本接口查询当前分组配置。

业务集成：开发者查询可用模型列表，用于选择合适的模型接入 AI+ 功能。
     * @param req DescribeAIModelsRequest
     * @return DescribeAIModelsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAIModelsResponse DescribeAIModels(DescribeAIModelsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAIModels", DescribeAIModelsResponse.class);
    }

    /**
     *查询 API Key 列表。分页查询指定云开发环境下的 API Key 访问凭证列表。支持按类型过滤（api_key 或 publish_key）。未指定类型时，默认仅返回 api_key 类型的记录。列表查询中 api_key 类型的令牌值将进行脱敏处理（仅保留前后各 6 位字符）；publish_key 类型始终返回完整明文。接口需要管理员权限。
     * @param req DescribeApiKeyListRequest
     * @return DescribeApiKeyListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeApiKeyListResponse DescribeApiKeyList(DescribeApiKeyListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeApiKeyList", DescribeApiKeyListResponse.class);
    }

    /**
     *[身份认证v4](https://docs.cloudbase.net/authentication-v4/introduce)-查询当前环境Auth服务配置(敏感字段掩码)
     * @param req DescribeAuthConfigRequest
     * @return DescribeAuthConfigResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAuthConfigResponse DescribeAuthConfig(DescribeAuthConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAuthConfig", DescribeAuthConfigResponse.class);
    }

    /**
     *本接口用于获取当前环境的安全域名列表。
云开发会校验网页应用请求的来源域名，您需要将来源域名加入到WEB安全域名列表中。
可以通过接口 [CreateAuthDomain](https://cloud.tencent.com/document/product/876/42764) 增加安全域名。
     * @param req DescribeAuthDomainsRequest
     * @return DescribeAuthDomainsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAuthDomainsResponse DescribeAuthDomains(DescribeAuthDomainsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAuthDomains", DescribeAuthDomainsResponse.class);
    }

    /**
     *[身份认证v4](https://docs.cloudbase.net/authentication-v4/introduce)-查询认证用户详情，返回包含Factors/Identities的完整用户对象
     * @param req DescribeAuthUserRequest
     * @return DescribeAuthUserResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAuthUserResponse DescribeAuthUser(DescribeAuthUserRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAuthUser", DescribeAuthUserResponse.class);
    }

    /**
     *[身份认证v4](https://docs.cloudbase.net/authentication-v4/introduce)-用于查询某环境下的认证用户，常出现在用户管理列表场景
     * @param req DescribeAuthUsersRequest
     * @return DescribeAuthUsersResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAuthUsersResponse DescribeAuthUsers(DescribeAuthUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAuthUsers", DescribeAuthUsersResponse.class);
    }

    /**
     *获取新套餐列表，含详情，如果传了PackageId，则只获取指定套餐详情
     * @param req DescribeBaasPackageListRequest
     * @return DescribeBaasPackageListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBaasPackageListResponse DescribeBaasPackageList(DescribeBaasPackageListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBaasPackageList", DescribeBaasPackageListResponse.class);
    }

    /**
     *获取云开发环境的计费相关信息。
包括环境的 状态、当前套餐、购买时间、到期时间 等。
     * @param req DescribeBillingInfoRequest
     * @return DescribeBillingInfoResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBillingInfoResponse DescribeBillingInfo(DescribeBillingInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBillingInfo", DescribeBillingInfoResponse.class);
    }

    /**
     *查询客户端详情。获取指定云开发环境下某个客户端的配置信息，包括客户端基本信息（名称、图标、描述）、OAuth 凭证（ClientId、ClientSecret）、安全域名、允许的 Scope 列表、Token 有效期、会话控制策略等。当客户端 ID 等于环境 ID 时，返回该环境的默认客户端配置。
     * @param req DescribeClientRequest
     * @return DescribeClientResponse
     * @throws TencentCloudSDKException
     */
    public DescribeClientResponse DescribeClient(DescribeClientRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeClient", DescribeClientResponse.class);
    }

    /**
     *获取云应用cos信息
     * @param req DescribeCloudAppCosInfoRequest
     * @return DescribeCloudAppCosInfoResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudAppCosInfoResponse DescribeCloudAppCosInfo(DescribeCloudAppCosInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudAppCosInfo", DescribeCloudAppCosInfoResponse.class);
    }

    /**
     *查询应用服务信息
     * @param req DescribeCloudAppInfoRequest
     * @return DescribeCloudAppInfoResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudAppInfoResponse DescribeCloudAppInfo(DescribeCloudAppInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudAppInfo", DescribeCloudAppInfoResponse.class);
    }

    /**
     *查询云应用服务列表信息
     * @param req DescribeCloudAppListRequest
     * @return DescribeCloudAppListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudAppListResponse DescribeCloudAppList(DescribeCloudAppListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudAppList", DescribeCloudAppListResponse.class);
    }

    /**
     *查询云应用服务版本信息
     * @param req DescribeCloudAppVersionRequest
     * @return DescribeCloudAppVersionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudAppVersionResponse DescribeCloudAppVersion(DescribeCloudAppVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudAppVersion", DescribeCloudAppVersionResponse.class);
    }

    /**
     *查询云应用服务版本列表信息
     * @param req DescribeCloudAppVersionListRequest
     * @return DescribeCloudAppVersionListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudAppVersionListResponse DescribeCloudAppVersionList(DescribeCloudAppVersionListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudAppVersionList", DescribeCloudAppVersionListResponse.class);
    }

    /**
     *获取云托管代码上传url
     * @param req DescribeCloudBaseBuildServiceRequest
     * @return DescribeCloudBaseBuildServiceResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudBaseBuildServiceResponse DescribeCloudBaseBuildService(DescribeCloudBaseBuildServiceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudBaseBuildService", DescribeCloudBaseBuildServiceResponse.class);
    }

    /**
     *查询构建日志
     * @param req DescribeCloudBaseRunBuildLogRequest
     * @return DescribeCloudBaseRunBuildLogResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudBaseRunBuildLogResponse DescribeCloudBaseRunBuildLog(DescribeCloudBaseRunBuildLogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudBaseRunBuildLog", DescribeCloudBaseRunBuildLogResponse.class);
    }

    /**
     *查询服务版本的详情，CPU和MEM  请使用CPUSize和MemSize
     * @param req DescribeCloudBaseRunServerVersionRequest
     * @return DescribeCloudBaseRunServerVersionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCloudBaseRunServerVersionResponse DescribeCloudBaseRunServerVersion(DescribeCloudBaseRunServerVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCloudBaseRunServerVersion", DescribeCloudBaseRunServerVersionResponse.class);
    }

    /**
     *本接口（DescribeCreateMySQLResult）用于查询开通Mysql结果。

`Response.Data.Status = "notexist"` 表示未开通，如果未开通，可以调用 [CreateMySQL](https://cloud.tencent.com/document/api/876/128186) 来开通
 `Response.Data. Status = "success"` 表示开通成功，Mysql开通成功后，可通过接口设置数据库账号相关功能包括但不限于【创建账号、删除账号、查询可授权权限列表、查询账号已有权限、修改主机、修改配置、修改账号库表权限】、集群操作相关【查询集群参数、修改集群参数】，连接设置相关【关闭外网、开通外网、查询集群信息】，备份回档相关【创建手动回档、删除手动回档、修改自动备份配置信息、查询备份文件列表、集群回档、查询任务列表、获取table列表、获取集群数据库列表、查询备份下载地址】，相关功能接口文档：[TDSQL-C MySQL API文档](https://cloud.tencent.com/document/product/1003/48106)，可以通过 [RunSql](https://cloud.tencent.com/document/api/876/127880) 接口来执行 sql 命令，比如创建表格、插入数据、删除表格等 MySql 命令。
     * @param req DescribeCreateMySQLResultRequest
     * @return DescribeCreateMySQLResultResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCreateMySQLResultResponse DescribeCreateMySQLResult(DescribeCreateMySQLResultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCreateMySQLResult", DescribeCreateMySQLResultResponse.class);
    }

    /**
     *查询资源点模式下的资源点用量
     * @param req DescribeCreditsUsageRequest
     * @return DescribeCreditsUsageResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCreditsUsageResponse DescribeCreditsUsage(DescribeCreditsUsageRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCreditsUsage", DescribeCreditsUsageResponse.class);
    }

    /**
     *查询资源点模式下的资源点用量及原始用量明细
     * @param req DescribeCreditsUsageDetailRequest
     * @return DescribeCreditsUsageDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCreditsUsageDetailResponse DescribeCreditsUsageDetail(DescribeCreditsUsageDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCreditsUsageDetail", DescribeCreditsUsageDetailResponse.class);
    }

    /**
     *根据指定指标名称，查询某环境在指定时间范围内的监控数据，返回按统计粒度聚合后的时序数据。
指标时效性说明：
本接口返回的指标均为基于采集上报的准实时监控数据，最小统计粒度 5 分钟，单点上报延迟一般为分钟级，并非按天或按小时结算的用量账单，二者口径不可混用。
请求数、调用次数、流量、QPS、响应时间、错误数、并发与资源用量等运行类指标（如数据库读写、云函数调用、云托管服务、身份认证与网关调用、大模型 Token 消耗、环境总 QPS 等），均为运行时实时计数或采样，按 5 分钟粒度聚合上报，延迟通常为分钟级。
容量类指标（如数据库容量、关系型数据库容量、内存使用量、存储容量、知识库容量等）为当前占用的准实时快照，反映的是周期内的资源占用情况。
用户登录日活（DayActive* 系列）为按天聚合指标，当天数值随登录行为持续累积，跨天后趋于稳定，不以 5 分钟粒度细分为瞬时值。
     * @param req DescribeCurveDataRequest
     * @return DescribeCurveDataResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCurveDataResponse DescribeCurveData(DescribeCurveDataRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCurveData", DescribeCurveDataResponse.class);
    }

    /**
     *[身份认证v4](https://docs.cloudbase.net/authentication-v4/introduce)-查询指定自定义OAuth Provider详情
     * @param req DescribeCustomAuthProviderRequest
     * @return DescribeCustomAuthProviderResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCustomAuthProviderResponse DescribeCustomAuthProvider(DescribeCustomAuthProviderRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCustomAuthProvider", DescribeCustomAuthProviderResponse.class);
    }

    /**
     *[身份认证v4](https://docs.cloudbase.net/authentication-v4/introduce)-查询当前环境已配置的自定义OAuth Provider，可按Type过滤。
注：微信小程序、微信公众号、微信开放平台、钉钉和飞书的身份源使用AuthV3版本的[获取第三方身份源列表](https://cloud.tencent.com/document/api/876/129353)接口查询。
     * @param req DescribeCustomAuthProvidersRequest
     * @return DescribeCustomAuthProvidersResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCustomAuthProvidersResponse DescribeCustomAuthProviders(DescribeCustomAuthProvidersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCustomAuthProviders", DescribeCustomAuthProvidersResponse.class);
    }

    /**
     *本接口（DescribeDatabaseACL）获取文档型数据库权限。
     * @param req DescribeDatabaseACLRequest
     * @return DescribeDatabaseACLResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDatabaseACLResponse DescribeDatabaseACL(DescribeDatabaseACLRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDatabaseACL", DescribeDatabaseACLResponse.class);
    }

    /**
     *查询云开发域名访问限制配置，返回指定环境下公网、VPC 两种来源的当前访问策略
（1）可以通过控制台调用查询域名访问控制。响应  Current 返回各来源（PUBLIC/VPC）当前生效的配置
（2）不产生写副作用
     * @param req DescribeEnvAccessControlRequest
     * @return DescribeEnvAccessControlResponse
     * @throws TencentCloudSDKException
     */
    public DescribeEnvAccessControlResponse DescribeEnvAccessControl(DescribeEnvAccessControlRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeEnvAccessControl", DescribeEnvAccessControlResponse.class);
    }

    /**
     *查询环境计费周期。
云开发环境的资源点都是按月结算的，每个月都有一定的抵扣额度。

例如：
  某个环境在 2026-01-05 购买了3个月个人版(到期时间: 2026-04-05)，则他可以在以下3个周期内，分别享有40000资源点的额度：
  1. 2026-01-05 ~ 2026-02-05 23:59:59
  2. 2026-02-06 ~ 2026-03-05 23:59:59
  3. 2026-03-06 ~ 2026-04-05 23:59:59

本接口，用于获取环境当前属于哪个计费周期内。
     * @param req DescribeEnvAccountCircleRequest
     * @return DescribeEnvAccountCircleResponse
     * @throws TencentCloudSDKException
     */
    public DescribeEnvAccountCircleResponse DescribeEnvAccountCircle(DescribeEnvAccountCircleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeEnvAccountCircle", DescribeEnvAccountCircleResponse.class);
    }

    /**
     *查询环境详细信息
     * @param req DescribeEnvInfoRequest
     * @return DescribeEnvInfoResponse
     * @throws TencentCloudSDKException
     */
    public DescribeEnvInfoResponse DescribeEnvInfo(DescribeEnvInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeEnvInfo", DescribeEnvInfoResponse.class);
    }

    /**
     *查询环境个数上限
     * @param req DescribeEnvLimitRequest
     * @return DescribeEnvLimitResponse
     * @throws TencentCloudSDKException
     */
    public DescribeEnvLimitResponse DescribeEnvLimit(DescribeEnvLimitRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeEnvLimit", DescribeEnvLimitResponse.class);
    }

    /**
     *获取可售卖的新套餐列表，含详情，如果传了PackageId，则只获取指定套餐详情
     * @param req DescribeEnvPlansRequest
     * @return DescribeEnvPlansResponse
     * @throws TencentCloudSDKException
     */
    public DescribeEnvPlansResponse DescribeEnvPlans(DescribeEnvPlansRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeEnvPlans", DescribeEnvPlansResponse.class);
    }

    /**
     *获取环境列表，含环境下的各个资源信息。尤其是各资源的唯一标识，是请求各资源的关键参数
     * @param req DescribeEnvsRequest
     * @return DescribeEnvsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeEnvsResponse DescribeEnvs(DescribeEnvsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeEnvs", DescribeEnvsResponse.class);
    }

    /**
     *查询网关版本信息
暂不鉴权
     * @param req DescribeGatewayVersionsRequest
     * @return DescribeGatewayVersionsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeGatewayVersionsResponse DescribeGatewayVersions(DescribeGatewayVersionsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeGatewayVersions", DescribeGatewayVersionsResponse.class);
    }

    /**
     *本接口DescribeHTTPServiceCachePurgeTask为只读查询，不修改任何缓存或环境资源，仅返回指定环境下域名缓存刷新任务的状态与时间等信息。通过PurgeHTTPServiceCache清除域名缓存后，可通过此接口传入任务id可查询清除任务状态、时间、缓存类型等信息。也可通过此接口查询历史任务记录。
     * @param req DescribeHTTPServiceCachePurgeTaskRequest
     * @return DescribeHTTPServiceCachePurgeTaskResponse
     * @throws TencentCloudSDKException
     */
    public DescribeHTTPServiceCachePurgeTaskResponse DescribeHTTPServiceCachePurgeTask(DescribeHTTPServiceCachePurgeTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeHTTPServiceCachePurgeTask", DescribeHTTPServiceCachePurgeTaskResponse.class);
    }

    /**
     *本接口DescribeHTTPServiceRoute用于查询环境下HTTP访问服务路由信息。可通过Filters过滤。如果不存在不会返回错误。HTTP访问服务提供了默认域名，通过本接口可直接获取默认域名。前置需已开通 HTTP 访问服务；调用CreateHTTPServiceRoute或者ModifyHTTPServiceRoute后可使用本接口查询创建或者修改结果
     * @param req DescribeHTTPServiceRouteRequest
     * @return DescribeHTTPServiceRouteResponse
     * @throws TencentCloudSDKException
     */
    public DescribeHTTPServiceRouteResponse DescribeHTTPServiceRoute(DescribeHTTPServiceRouteRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeHTTPServiceRoute", DescribeHTTPServiceRouteResponse.class);
    }

    /**
     *查询静态托管域名任务状态
     * @param req DescribeHostingDomainTaskRequest
     * @return DescribeHostingDomainTaskResponse
     * @throws TencentCloudSDKException
     */
    public DescribeHostingDomainTaskResponse DescribeHostingDomainTask(DescribeHostingDomainTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeHostingDomainTask", DescribeHostingDomainTaskResponse.class);
    }

    /**
     *查询指定云开发环境的登录策略配置。包括手机号短信登录、邮箱登录、用户名密码登录和匿名登录方式的开启状态，同时包含短信验证码发送通道、MFA 多因子认证和密码的更新策略。
     * @param req DescribeLoginConfigRequest
     * @return DescribeLoginConfigResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLoginConfigResponse DescribeLoginConfig(DescribeLoginConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLoginConfig", DescribeLoginConfigResponse.class);
    }

    /**
     *查询云开发平台支持的托管类型 AI 模型列表。

托管类型模型由云开发平台统一接入和管理，用户无需自行配置模型服务地址和访问密钥，开通后即可直接使用。返回结果按模型分组（Group）组织，包含各模型的规格参数（ModelSpec）和计费信息（ModelChargingInfo）。

通常在以下场景中使用：

开通托管模型前：通过本接口查询平台支持的托管模型及其规格，结合 [UpdateAIModel](https://cloud.tencent.com/document/product/876/131316) 接口完成模型配置。
     * @param req DescribeManagedAIModelListRequest
     * @return DescribeManagedAIModelListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeManagedAIModelListResponse DescribeManagedAIModelList(DescribeManagedAIModelListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeManagedAIModelList", DescribeManagedAIModelListResponse.class);
    }

    /**
     *本接口（DescribeMySQLClusterDetail）查询Mysql集群信息。

调用该接口前需要先查询Mysql是否开通，可通过 [DescribeCreateMySQLResult ](https://cloud.tencent.com/document/api/876/128185) 查询，只有已开通的才能查到集群信息，Mysql开通成功后，可通过接口设置数据库账号相关功能包括但不限于【创建账号、删除账号、查询可授权权限列表、查询账号已有权限、修改主机、修改配置、修改账号库表权限】、集群操作相关【查询集群参数、修改集群参数】，连接设置相关【关闭外网、开通外网、查询集群信息】，备份回档相关【创建手动回档、删除手动回档、修改自动备份配置信息、查询备份文件列表、集群回档、查询任务列表、获取table列表、获取集群数据库列表、查询备份下载地址】，相关功能接口文档：[TDSQL-C MySQL API文档](https://cloud.tencent.com/document/product/1003/48106)，可以通过 [RunSql](https://cloud.tencent.com/document/api/876/127880) 接口来执行 MySql 命令，比如创建表格、插入数据、删除表格等 MySql 命令。
     * @param req DescribeMySQLClusterDetailRequest
     * @return DescribeMySQLClusterDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeMySQLClusterDetailResponse DescribeMySQLClusterDetail(DescribeMySQLClusterDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeMySQLClusterDetail", DescribeMySQLClusterDetailResponse.class);
    }

    /**
     *本接口（DescribeMySQLTaskStatus）用于查询Mysql任务状态。
     * @param req DescribeMySQLTaskStatusRequest
     * @return DescribeMySQLTaskStatusResponse
     * @throws TencentCloudSDKException
     */
    public DescribeMySQLTaskStatusResponse DescribeMySQLTaskStatus(DescribeMySQLTaskStatusRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeMySQLTaskStatus", DescribeMySQLTaskStatusResponse.class);
    }

    /**
     *查询 Realtime 配置信息，包括冻结状态，连接数量、消息频率、消息大小等设置
     * @param req DescribePGRealtimeSettingsRequest
     * @return DescribePGRealtimeSettingsResponse
     * @throws TencentCloudSDKException
     */
    public DescribePGRealtimeSettingsResponse DescribePGRealtimeSettings(DescribePGRealtimeSettingsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribePGRealtimeSettings", DescribePGRealtimeSettingsResponse.class);
    }

    /**
     *本接口（DescribePGUserMigration）用于查询目标环境指定 migration 详情。
     * @param req DescribePGUserMigrationRequest
     * @return DescribePGUserMigrationResponse
     * @throws TencentCloudSDKException
     */
    public DescribePGUserMigrationResponse DescribePGUserMigration(DescribePGUserMigrationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribePGUserMigration", DescribePGUserMigrationResponse.class);
    }

    /**
     *查询平台版资源计费周期。
云开发平台版资源点都是按月结算的，每个月都有一定的抵扣额度。

例如：
  某个平台版在 2026-01-05 购买了3个月(到期时间: 2026-04-05)，则他可以在以下3个周期内，分别享有40000资源点的额度：
  1. 2026-01-05 ~ 2026-02-05 23:59:59
  2. 2026-02-06 ~ 2026-03-05 23:59:59
  3. 2026-03-06 ~ 2026-04-05 23:59:59

本接口，用于获取平台版当前属于哪个计费周期内。

影响范围：只读查询，不影响平台版资源
使用场景：控制台资源用量页面/API 主动查询当前计费周期等
     * @param req DescribePlatformAccountCircleRequest
     * @return DescribePlatformAccountCircleResponse
     * @throws TencentCloudSDKException
     */
    public DescribePlatformAccountCircleResponse DescribePlatformAccountCircle(DescribePlatformAccountCircleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribePlatformAccountCircle", DescribePlatformAccountCircleResponse.class);
    }

    /**
     *查询平台版本资源点模式下的资源点用量
     * @param req DescribePlatformCreditsUsageRequest
     * @return DescribePlatformCreditsUsageResponse
     * @throws TencentCloudSDKException
     */
    public DescribePlatformCreditsUsageResponse DescribePlatformCreditsUsage(DescribePlatformCreditsUsageRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribePlatformCreditsUsage", DescribePlatformCreditsUsageResponse.class);
    }

    /**
     *查询平台版资源点模式下的资源点用量及原始用量明细
     * @param req DescribePlatformCreditsUsageDetailRequest
     * @return DescribePlatformCreditsUsageDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribePlatformCreditsUsageDetailResponse DescribePlatformCreditsUsageDetail(DescribePlatformCreditsUsageDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribePlatformCreditsUsageDetail", DescribePlatformCreditsUsageDetailResponse.class);
    }

    /**
     *查询指定平台版（云开发）环境的资源使用情况。支持指定查询时间范围（起始/结束日期），按资源类型返回各资源指标的用量及用量明细（按天）。
用量信息包含：
资源点用量（Credits）：该指标/资源折算后的计费资源点数；
原始用量值（UsageValue）：如流量、调用次数、容量等实际用量；
原始用量单位（UsageUnit）：如次、Byte、MB、GBs、核秒、QPS 等；
按天用量明细（DailyUsageList）：包含每天日期、当日用量值及当日资源点。
影响范围 只读查询，不改变任何资源状态。
使用场景 控制台「用量」页面 / 开放 API 查询平台版环境用量。
**数据实时性说明** 本接口返回的是已结算用量，并非秒级实时监控数据，各指标的更新粒度与数据延迟如下：
存储容量类指标（如 Capacity、EnvAllocatedCapacity、Storage）按"自然日"统计，通常在次日凌晨完成前一日核算后才刷新；查询当日的值往往还未最终结算或显示为预估/0，需次日才能查询到完整数据。
计算与调用类指标（如 Invocation、ReadRequests、WriteRequests、MemoryUse、Ccu、CPU、Mem 等）按小时聚合，隔天进行计算落库；查询范围的汇总值可能包含当日实时累计，而按天明细只包含已结算的历史完整日。
流量类指标（如 Flux、Outflow、CDN/CI 流量等）中，云存储、CDN 流量多按天结算，云函数外网出流量按小时，均存在最多约 1 天的对账延迟。
资源点（Credits）不是独立实时计数，而是由原始用量按 CreditsScale 换算而来，折算随底层原始指标一起更新；免费额度内的消耗通常显示为 0。
按天用量明细（DailyUsageList）只返回已结算的完整日数据，当前进行中的当日一般不会完整出现在列表中；而指标层级的汇总字段 UsageValue 可能已包含当日实时累计，二者统计口径不同，不能简单相加比对。
     * @param req DescribePlatformEnvUsageRequest
     * @return DescribePlatformEnvUsageResponse
     * @throws TencentCloudSDKException
     */
    public DescribePlatformEnvUsageResponse DescribePlatformEnvUsage(DescribePlatformEnvUsageRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribePlatformEnvUsage", DescribePlatformEnvUsageResponse.class);
    }

    /**
     *本接口DescribePlatformHTTPServiceCachePurgeTask为只读查询，不修改任何缓存或平台资源，仅返回指定平台下域名缓存刷新任务的状态与时间等信息。通过PurgePlatformHTTPServiceCache清除域名缓存后，可通过此接口传入任务id可查询清除任务状态、时间、缓存类型等信息。也可通过此接口查询历史任务记录。
     * @param req DescribePlatformHTTPServiceCachePurgeTaskRequest
     * @return DescribePlatformHTTPServiceCachePurgeTaskResponse
     * @throws TencentCloudSDKException
     */
    public DescribePlatformHTTPServiceCachePurgeTaskResponse DescribePlatformHTTPServiceCachePurgeTask(DescribePlatformHTTPServiceCachePurgeTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribePlatformHTTPServiceCachePurgeTask", DescribePlatformHTTPServiceCachePurgeTaskResponse.class);
    }

    /**
     *本接口DescribeHTTPServiceRoute用于查询平台版下HTTP访问服务路由信息。可通过Filters过滤。如果不存在不会返回错误。HTTP访问服务提供了默认域名，通过本接口可直接获取默认域名。前置需已开通 HTTP 访问服务；调用CreateHTTPServiceRoute或者ModifyHTTPServiceRoute后可使用本接口查询创建或者修改结果
     * @param req DescribePlatformHTTPServiceRouteRequest
     * @return DescribePlatformHTTPServiceRouteResponse
     * @throws TencentCloudSDKException
     */
    public DescribePlatformHTTPServiceRouteResponse DescribePlatformHTTPServiceRoute(DescribePlatformHTTPServiceRouteRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribePlatformHTTPServiceRoute", DescribePlatformHTTPServiceRouteResponse.class);
    }

    /**
     *查询平台版资源信息列表，返回信息包括

1.平台版基础信息如资源id，所属地域等;
2.计费相关信息如：购买/过期时间，资源规格，计费状态等; 
3.底层资源信息如：存储，日志，静态托管等资源信息等;

入参支持platformIds，可查询指定平台版套餐信息

影响范围：查询接口，返回当前用户账号下平台版资源信息
使用场景：控制台展示平台版套餐信息/查平台版资源详情/资源状态
     * @param req DescribePlatformsRequest
     * @return DescribePlatformsResponse
     * @throws TencentCloudSDKException
     */
    public DescribePlatformsResponse DescribePlatforms(DescribePlatformsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribePlatforms", DescribePlatformsResponse.class);
    }

    /**
     *查询指定指标的配额使用量
     * @param req DescribeQuotaDataRequest
     * @return DescribeQuotaDataResponse
     * @throws TencentCloudSDKException
     */
    public DescribeQuotaDataResponse DescribeQuotaData(DescribeQuotaDataRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeQuotaData", DescribeQuotaDataResponse.class);
    }

    /**
     *查询资源基础权限。

查询云函数、云存储和数据库表的基础权限配置。支持单个资源查询和批量查询。
     * @param req DescribeResourcePermissionRequest
     * @return DescribeResourcePermissionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourcePermissionResponse DescribeResourcePermission(DescribeResourcePermissionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourcePermission", DescribeResourcePermissionResponse.class);
    }

    /**
     *查询数据库安全规则。
安全规则，用于控制C端用户的访问权限。详见 [安全规则介绍](https://cloud.tencent.com/document/product/876/123478) 。
     * @param req DescribeSafeRuleRequest
     * @return DescribeSafeRuleResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSafeRuleResponse DescribeSafeRule(DescribeSafeRuleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSafeRule", DescribeSafeRuleResponse.class);
    }

    /**
     *查看当前环境下静态托管资源信息，根据返回结果判断静态资源的状态
     * @param req DescribeStaticStoreRequest
     * @return DescribeStaticStoreResponse
     * @throws TencentCloudSDKException
     */
    public DescribeStaticStoreResponse DescribeStaticStore(DescribeStaticStoreRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeStaticStore", DescribeStaticStoreResponse.class);
    }

    /**
     *本接口（DescribeTable）用于查询文档型数据库表的相关信息，包括索引等信息。

接口入参中的 Tag 为文档型数据库的实例 Id，可以通过 [DescribeEnvs](https://cloud.tencent.com/document/api/876/34820) 接口返回的 EnvList[0].Databases[0].InstanceId 获取。
     * @param req DescribeTableRequest
     * @return DescribeTableResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTableResponse DescribeTable(DescribeTableRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTable", DescribeTableResponse.class);
    }

    /**
     *本接口(DescribeTables)用于查询文档型数据库所有表信息，包括表名、表中数据条数、表中数据量、索引个数及索引的大小等。
     * @param req DescribeTablesRequest
     * @return DescribeTablesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTablesResponse DescribeTables(DescribeTablesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTables", DescribeTablesResponse.class);
    }

    /**
     *本接口（DescribeTaskResult）用于查询任务结果。
     * @param req DescribeTaskResultRequest
     * @return DescribeTaskResultResponse
     * @throws TencentCloudSDKException
     */
    public DescribeTaskResultResponse DescribeTaskResult(DescribeTaskResultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeTaskResult", DescribeTaskResultResponse.class);
    }

    /**
     *查询tcb用户列表
     * @param req DescribeUserListRequest
     * @return DescribeUserListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeUserListResponse DescribeUserList(DescribeUserListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeUserList", DescribeUserListResponse.class);
    }

    /**
     *本接口用于销毁云开发环境。
云开发环境遵循腾讯云包年包月预付费产品生命周期，因此环境销毁需要分两步：
1. 资源退费。此时会根据当前环境剩余有效期，自动退还相关费用(代金券不退)。退款后，环境进入隔离期。
2. 环境删除。环境在进入隔离期后15天会自动删除。也可以通过本接口，指定 IsForce=true 来强制删除隔离期环境。

**注意**⚠️
  1. 环境退费后进入隔离期，则所有资源均无法访问，控制台无法操作和管理。
  2. 环境被彻底删除后，所有数据均无法找回。请谨慎操作。

可以通过接口 [tcb:DescribeBillingInfo](https://cloud.tencent.com/document/product/876/94390) 查询环境计费状态。
     * @param req DestroyEnvRequest
     * @return DestroyEnvResponse
     * @throws TencentCloudSDKException
     */
    public DestroyEnvResponse DestroyEnv(DestroyEnvRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DestroyEnv", DestroyEnvResponse.class);
    }

    /**
     *本接口（DestroyMySQL）用于销毁Mysql。

销毁后可以通过 [DescribeMySQLTaskStatus](https://cloud.tencent.com/document/api/876/128183) 接口查询销毁结果，如果 `Response.Data. Status = FAILED ` 表示销毁失败，可以重新调用销毁接口重试。
     * @param req DestroyMySQLRequest
     * @return DestroyMySQLResponse
     * @throws TencentCloudSDKException
     */
    public DestroyMySQLResponse DestroyMySQL(DestroyMySQLRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DestroyMySQL", DestroyMySQLResponse.class);
    }

    /**
     *用户可以调用本接口，删除平台版套餐下的指定平台版环境。
     * @param req DestroyPlatformEnvRequest
     * @return DestroyPlatformEnvResponse
     * @throws TencentCloudSDKException
     */
    public DestroyPlatformEnvResponse DestroyPlatformEnv(DestroyPlatformEnvRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DestroyPlatformEnv", DestroyPlatformEnvResponse.class);
    }

    /**
     *销毁静态托管资源，该接口创建异步销毁任务，资源最终状态可从DestroyStaticStore接口查看
     * @param req DestroyStaticStoreRequest
     * @return DestroyStaticStoreResponse
     * @throws TencentCloudSDKException
     */
    public DestroyStaticStoreResponse DestroyStaticStore(DestroyStaticStoreRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DestroyStaticStore", DestroyStaticStoreResponse.class);
    }

    /**
     *获取云函数地址并下载zip包
     * @param req DownloadFunctionRequest
     * @return DownloadFunctionResponse
     * @throws TencentCloudSDKException
     */
    public DownloadFunctionResponse DownloadFunction(DownloadFunctionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DownloadFunction", DownloadFunctionResponse.class);
    }

    /**
     *当前环境下开启 Postgresql 数据库文档插件能力，开启后会在指定  EnvId 的 PostgreSQL 实例下自动生成  pgdoc schema 以提供文档能力，不会额外产生费用，可以云开发控制或云 API 开启使用。
当前支持地域已环境开通时所在地域为准。
     * @param req EnablePGDocumentExtRequest
     * @return EnablePGDocumentExtResponse
     * @throws TencentCloudSDKException
     */
    public EnablePGDocumentExtResponse EnablePGDocumentExt(EnablePGDocumentExtRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "EnablePGDocumentExt", EnablePGDocumentExtResponse.class);
    }

    /**
     *在Postgres数据库上执行SQL
     * @param req ExecutePGSqlRequest
     * @return ExecutePGSqlResponse
     * @throws TencentCloudSDKException
     */
    public ExecutePGSqlResponse ExecutePGSql(ExecutePGSqlRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ExecutePGSql", ExecutePGSqlResponse.class);
    }

    /**
     *获取云函数详情
     * @param req GetFunctionRequest
     * @return GetFunctionResponse
     * @throws TencentCloudSDKException
     */
    public GetFunctionResponse GetFunction(GetFunctionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetFunction", GetFunctionResponse.class);
    }

    /**
     *查询指定云开发环境下的身份认证源列表。返回该环境已配置的所有身份认证源信息，包括第三方登录（OAuth、OIDC、SAML）、微信小程序登录、自定义登录和邮箱登录等。返回结果包含认证源基本信息、关联应用、配置状态及启用情况。若自定义登录或邮箱登录的身份源尚未创建，接口会自动追加一个默认关闭状态的身份源记录。
     * @param req GetProvidersRequest
     * @return GetProvidersResponse
     * @throws TencentCloudSDKException
     */
    public GetProvidersResponse GetProviders(GetProvidersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetProviders", GetProvidersResponse.class);
    }

    /**
     *该接口根据传入的查询参数返回相关函数信息。
     * @param req ListFunctionsRequest
     * @return ListFunctionsResponse
     * @throws TencentCloudSDKException
     */
    public ListFunctionsResponse ListFunctions(ListFunctionsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListFunctions", ListFunctionsResponse.class);
    }

    /**
     *本接口（ListPGUserMigrations）用于查询目标环境已应用的用户 migration 列表。
     * @param req ListPGUserMigrationsRequest
     * @return ListPGUserMigrationsResponse
     * @throws TencentCloudSDKException
     */
    public ListPGUserMigrationsResponse ListPGUserMigrations(ListPGUserMigrationsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListPGUserMigrations", ListPGUserMigrationsResponse.class);
    }

    /**
     *本接口(ListTables)用于查询文档型数据库所有表信息，包括表名、表中数据条数、表中数据量、索引个数及索引的大小等。

该接口跟 [DescribeTables](https://cloud.tencent.com/document/api/876/127962) 接口功能一致，后续该接口可能会下线，请使用 [DescribeTable](https://cloud.tencent.com/document/api/876/127962)接口。
     * @param req ListTablesRequest
     * @return ListTablesResponse
     * @throws TencentCloudSDKException
     */
    public ListTablesResponse ListTables(ListTablesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListTables", ListTablesResponse.class);
    }

    /**
     *启停AI模型，只支持内置分组 cloudbase 和 hunyuan-image
     * @param req ModifyAIModelStatusRequest
     * @return ModifyAIModelStatusResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAIModelStatusResponse ModifyAIModelStatus(ModifyAIModelStatusRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAIModelStatus", ModifyAIModelStatusResponse.class);
    }

    /**
     *[身份认证v4](https://docs.cloudbase.net/authentication-v4/introduce)-增量修改当前环境Auth服务配置(PATCH语义，未传字段保持不变)
     * @param req ModifyAuthConfigRequest
     * @return ModifyAuthConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAuthConfigResponse ModifyAuthConfig(ModifyAuthConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAuthConfig", ModifyAuthConfigResponse.class);
    }

    /**
     *[身份认证v4](https://docs.cloudbase.net/authentication-v4/introduce)-把指定Auth邮件模板正文置空以恢复内置默认模板
     * @param req ModifyAuthEmailTemplateRequest
     * @return ModifyAuthEmailTemplateResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAuthEmailTemplateResponse ModifyAuthEmailTemplate(ModifyAuthEmailTemplateRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAuthEmailTemplate", ModifyAuthEmailTemplateResponse.class);
    }

    /**
     *[身份认证v4](https://docs.cloudbase.net/authentication-v4/introduce)-更新认证用户，支持增量PATCH语义、封禁/解封
     * @param req ModifyAuthUserRequest
     * @return ModifyAuthUserResponse
     * @throws TencentCloudSDKException
     */
    public ModifyAuthUserResponse ModifyAuthUser(ModifyAuthUserRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyAuthUser", ModifyAuthUserResponse.class);
    }

    /**
     *修改客户端配置。采用增量更新策略，仅更新请求中传入的非空字段，未传入的字段保持原值不变。支持修改客户端基本信息（名称、图标、描述、主页地址）、安全域名、允许的 Scope 列表、Token 有效期、会话控制策略及启用状态等配置。
Id、Secret、CreatedAt、Meta 等字段在该接口中不可修改，当客户端 ID 等于环境 ID 且客户端尚未创建时，将自动创建默认客户端配置。
     * @param req ModifyClientRequest
     * @return ModifyClientResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClientResponse ModifyClient(ModifyClientRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClient", ModifyClientResponse.class);
    }

    /**
     *修改日志主题
     * @param req ModifyClsTopicRequest
     * @return ModifyClsTopicResponse
     * @throws TencentCloudSDKException
     */
    public ModifyClsTopicResponse ModifyClsTopic(ModifyClsTopicRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyClsTopic", ModifyClsTopicResponse.class);
    }

    /**
     *[身份认证v4](https://docs.cloudbase.net/authentication-v4/introduce)-增量修改自定义OAuth Provider(PATCH语义)。
注：微信小程序、微信公众号、微信开放平台、钉钉和飞书的身份源可使用AuthV3版本的[修改第三方身份源](https://cloud.tencent.com/document/api/876/129350)接口来修改。
     * @param req ModifyCustomAuthProviderRequest
     * @return ModifyCustomAuthProviderResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCustomAuthProviderResponse ModifyCustomAuthProvider(ModifyCustomAuthProviderRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCustomAuthProvider", ModifyCustomAuthProviderResponse.class);
    }

    /**
     *本接口（ModifyDatabaseACL）用于修改文档型数据库权限。
     * @param req ModifyDatabaseACLRequest
     * @return ModifyDatabaseACLResponse
     * @throws TencentCloudSDKException
     */
    public ModifyDatabaseACLResponse ModifyDatabaseACL(ModifyDatabaseACLRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyDatabaseACL", ModifyDatabaseACLResponse.class);
    }

    /**
     *更新环境信息
     * @param req ModifyEnvRequest
     * @return ModifyEnvResponse
     * @throws TencentCloudSDKException
     */
    public ModifyEnvResponse ModifyEnv(ModifyEnvRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyEnv", ModifyEnvResponse.class);
    }

    /**
     *云开发域名访问限制配置
（1）影响指定环境下域名来源访问策略，包含公网与 VPC 白名单
（2）可以通过配置 VPC 白名单指定放通特定 VPC 来源的请求
（3）可以通过云开发控制台调用修改访问配置，修改后可通过查询接口核对生效配置
     * @param req ModifyEnvAccessControlRequest
     * @return ModifyEnvAccessControlResponse
     * @throws TencentCloudSDKException
     */
    public ModifyEnvAccessControlResponse ModifyEnvAccessControl(ModifyEnvAccessControlRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyEnvAccessControl", ModifyEnvAccessControlResponse.class);
    }

    /**
     *修改环境额外配置
     * @param req ModifyEnvExtraRequest
     * @return ModifyEnvExtraResponse
     * @throws TencentCloudSDKException
     */
    public ModifyEnvExtraResponse ModifyEnvExtra(ModifyEnvExtraRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyEnvExtra", ModifyEnvExtraResponse.class);
    }

    /**
     *本接口用于变更云开发环境套餐。
该接口会自动下单并支付，会在腾讯云账户中扣除余额（余额不足会下单失败）。
该接口支持自动扣除代金券（AutoVoucher=true时），符合条件的代金券会被自动扣除。
     * @param req ModifyEnvPlanRequest
     * @return ModifyEnvPlanResponse
     * @throws TencentCloudSDKException
     */
    public ModifyEnvPlanResponse ModifyEnvPlan(ModifyEnvPlanRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyEnvPlan", ModifyEnvPlanResponse.class);
    }

    /**
     *本接口ModifyHTTPServiceRoute用于修改HTTP访问服务路由。支持增量修改，对应字段不传参数则不修改
     * @param req ModifyHTTPServiceRouteRequest
     * @return ModifyHTTPServiceRouteResponse
     * @throws TencentCloudSDKException
     */
    public ModifyHTTPServiceRouteResponse ModifyHTTPServiceRoute(ModifyHTTPServiceRouteRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyHTTPServiceRoute", ModifyHTTPServiceRouteResponse.class);
    }

    /**
     *修改指定云开发环境的登录策略配置。支持开启或关闭手机号短信登录、邮箱登录、用户名密码登录和匿名登录，同时可配置短信验证码发送通道、MFA 多因子认证和密码更新策略。
修改后立即生效，影响该环境下所有终端用户的登录行为。
     * @param req ModifyLoginConfigRequest
     * @return ModifyLoginConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifyLoginConfigResponse ModifyLoginConfig(ModifyLoginConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyLoginConfig", ModifyLoginConfigResponse.class);
    }

    /**
     *对 PG 独享实例变配
     * @param req ModifyPGInstanceSpecRequest
     * @return ModifyPGInstanceSpecResponse
     * @throws TencentCloudSDKException
     */
    public ModifyPGInstanceSpecResponse ModifyPGInstanceSpec(ModifyPGInstanceSpecRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyPGInstanceSpec", ModifyPGInstanceSpecResponse.class);
    }

    /**
     *修改 Realtime 配置信息，可开启/关闭 Realtime 能力，关闭后断开所有已有连接。可更改 连接数、消息频率、消息体积等限制。

使用时可配合 DescribePGRealtimeSettings 获取目前配置，基于当前配置可按需增量调整。

资源描述六段式为 `qcs::tcb:${Region}:uin/:env/${EnvId}`
     * @param req ModifyPGRealtimeSettingsRequest
     * @return ModifyPGRealtimeSettingsResponse
     * @throws TencentCloudSDKException
     */
    public ModifyPGRealtimeSettingsResponse ModifyPGRealtimeSettings(ModifyPGRealtimeSettingsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyPGRealtimeSettings", ModifyPGRealtimeSettingsResponse.class);
    }

    /**
     *修改平台版环境信息
     * @param req ModifyPlatformEnvRequest
     * @return ModifyPlatformEnvResponse
     * @throws TencentCloudSDKException
     */
    public ModifyPlatformEnvResponse ModifyPlatformEnv(ModifyPlatformEnvRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyPlatformEnv", ModifyPlatformEnvResponse.class);
    }

    /**
     *本接口ModifyHTTPServiceRoute用于修改平台版HTTP访问服务路由。支持增量修改，对应字段不传参数则不修改
     * @param req ModifyPlatformHTTPServiceRouteRequest
     * @return ModifyPlatformHTTPServiceRouteResponse
     * @throws TencentCloudSDKException
     */
    public ModifyPlatformHTTPServiceRouteResponse ModifyPlatformHTTPServiceRoute(ModifyPlatformHTTPServiceRouteRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyPlatformHTTPServiceRoute", ModifyPlatformHTTPServiceRouteResponse.class);
    }

    /**
     *修改身份认证源。更新指定云开发环境下已有身份认证源的配置信息，支持修改基本信息（名称、图标、描述）、协议连接配置（ClientId、ClientSecret、端点地址等）、登录行为控制（透传模式、自动注册、邮箱/手机号自动关联）以及启用状态。
对于 OIDC 类型身份源，修改 Issuer 后将自动通过 OpenID Connect Discovery 重新获取端点配置。
若自定义登录（CUSTOM）或邮箱登录（EMAIL）身份源尚不存在，调用该接口时将自动创建。
     * @param req ModifyProviderRequest
     * @return ModifyProviderResponse
     * @throws TencentCloudSDKException
     */
    public ModifyProviderResponse ModifyProvider(ModifyProviderRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyProvider", ModifyProviderResponse.class);
    }

    /**
     *修改资源基础权限。

修改云函数、云存储和数据库表的基础权限配置。支持预定义权限级别和自定义安全规则两种方式配置资源访问权限。
     * @param req ModifyResourcePermissionRequest
     * @return ModifyResourcePermissionResponse
     * @throws TencentCloudSDKException
     */
    public ModifyResourcePermissionResponse ModifyResourcePermission(ModifyResourcePermissionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyResourcePermission", ModifyResourcePermissionResponse.class);
    }

    /**
     *设置数据库安全规则。
安全规则，用于控制C端用户的访问权限。详见 [安全规则介绍 ](https://cloud.tencent.com/document/product/876/123478)。
     * @param req ModifySafeRuleRequest
     * @return ModifySafeRuleResponse
     * @throws TencentCloudSDKException
     */
    public ModifySafeRuleResponse ModifySafeRule(ModifySafeRuleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifySafeRule", ModifySafeRuleResponse.class);
    }

    /**
     *修改指定云开发环境已绑定的外部云存储源配置。
修改之后，大约3~5分钟生效。

注意⚠️
本接口仅更新存储源绑定关系，不会迁移您的数据。
     * @param req ModifyStorageSourceRequest
     * @return ModifyStorageSourceResponse
     * @throws TencentCloudSDKException
     */
    public ModifyStorageSourceResponse ModifyStorageSource(ModifyStorageSourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyStorageSource", ModifyStorageSourceResponse.class);
    }

    /**
     *修改tcb用户
     * @param req ModifyUserRequest
     * @return ModifyUserResponse
     * @throws TencentCloudSDKException
     */
    public ModifyUserResponse ModifyUser(ModifyUserRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyUser", ModifyUserResponse.class);
    }

    /**
     *本接口（PreviewPGUserMigrations）用于预览SQL migrations 在远端的执行计划，不实际执行SQL。
     * @param req PreviewPGUserMigrationsRequest
     * @return PreviewPGUserMigrationsResponse
     * @throws TencentCloudSDKException
     */
    public PreviewPGUserMigrationsResponse PreviewPGUserMigrations(PreviewPGUserMigrationsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "PreviewPGUserMigrations", PreviewPGUserMigrationsResponse.class);
    }

    /**
     *本接口PurgeHTTPServiceCache为异步操作，清除指定环境下 HTTPService 域名的缓存，操作不可逆，仅影响指定 Domain 的缓存命中，不影响源站数据。用于清除HTTP访问服务域名缓存。支持刷新CDN和EO两种类型。清除缓存后会生成任务id，通过DescribeHTTPServiceCachePurgeTask传入任务id可查询任务进度和详细信息。
     * @param req PurgeHTTPServiceCacheRequest
     * @return PurgeHTTPServiceCacheResponse
     * @throws TencentCloudSDKException
     */
    public PurgeHTTPServiceCacheResponse PurgeHTTPServiceCache(PurgeHTTPServiceCacheRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "PurgeHTTPServiceCache", PurgeHTTPServiceCacheResponse.class);
    }

    /**
     *本接口PurgePlatformHTTPServiceCache为异步操作，清除指定平台下 HTTPService 域名的缓存，操作不可逆，仅影响指定 Domain 的缓存命中，不影响源站数据。用于清除HTTP访问服务域名缓存。支持刷新CDN和EO两种类型。清除缓存后会生成任务id，通过DescribePlatformHTTPServiceCachePurgeTask传入任务id可查询任务进度和详细信息。
     * @param req PurgePlatformHTTPServiceCacheRequest
     * @return PurgePlatformHTTPServiceCacheResponse
     * @throws TencentCloudSDKException
     */
    public PurgePlatformHTTPServiceCacheResponse PurgePlatformHTTPServiceCache(PurgePlatformHTTPServiceCacheRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "PurgePlatformHTTPServiceCache", PurgePlatformHTTPServiceCacheResponse.class);
    }

    /**
     *本接口（PushPGUserMigrations）用于批量应用Migrations。
     * @param req PushPGUserMigrationsRequest
     * @return PushPGUserMigrationsResponse
     * @throws TencentCloudSDKException
     */
    public PushPGUserMigrationsResponse PushPGUserMigrations(PushPGUserMigrationsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "PushPGUserMigrations", PushPGUserMigrationsResponse.class);
    }

    /**
     *从环境池里立即取出1个环境
     * @param req ReleaseEnvRequest
     * @return ReleaseEnvResponse
     * @throws TencentCloudSDKException
     */
    public ReleaseEnvResponse ReleaseEnv(ReleaseEnvRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ReleaseEnv", ReleaseEnvResponse.class);
    }

    /**
     *本接口用于云开发环境套餐续费。
该接口会自动下单并支付，会在腾讯云账户中扣除余额（余额不足会下单失败）。
该接口支持自动扣除代金券（AutoVoucher=true时），符合条件的代金券会被自动扣除。
     * @param req RenewEnvRequest
     * @return RenewEnvResponse
     * @throws TencentCloudSDKException
     */
    public RenewEnvResponse RenewEnv(RenewEnvRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RenewEnv", RenewEnvResponse.class);
    }

    /**
     *本接口（RepairPGUserMigrationHistory）用于受控修复 history，只修改 user_schema_migrations，不执行 SQL。
     * @param req RepairPGUserMigrationHistoryRequest
     * @return RepairPGUserMigrationHistoryResponse
     * @throws TencentCloudSDKException
     */
    public RepairPGUserMigrationHistoryResponse RepairPGUserMigrationHistory(RepairPGUserMigrationHistoryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RepairPGUserMigrationHistory", RepairPGUserMigrationHistoryResponse.class);
    }

    /**
     *修改 PG 实例用户角色密码。
     * @param req ResetPGAccountPasswordRequest
     * @return ResetPGAccountPasswordResponse
     * @throws TencentCloudSDKException
     */
    public ResetPGAccountPasswordResponse ResetPGAccountPassword(ResetPGAccountPasswordRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ResetPGAccountPassword", ResetPGAccountPasswordResponse.class);
    }

    /**
     *本接口（RunCommands）用于执行文档型数据库命令。
     * @param req RunCommandsRequest
     * @return RunCommandsResponse
     * @throws TencentCloudSDKException
     */
    public RunCommandsResponse RunCommands(RunCommandsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RunCommands", RunCommandsResponse.class);
    }

    /**
     *本接口（RunSql）用于执行MySQL语句。

该接口用来执行 MySql 语句，比如创建表格、插入数据、修改数据、删除字段、添加索引等可以通过sql 语句实现的都可以使用该接口。

调用该接口前需要先查询Mysql是否开通，可通过 [DescribeCreateMySQLResult ](https://cloud.tencent.com/document/api/876/128185) 查询，只有开通成功才能操作。
     * @param req RunSqlRequest
     * @return RunSqlResponse
     * @throws TencentCloudSDKException
     */
    public RunSqlResponse RunSql(RunSqlRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RunSql", RunSqlResponse.class);
    }

    /**
     *搜索用户调用日志
     * @param req SearchClsLogRequest
     * @return SearchClsLogResponse
     * @throws TencentCloudSDKException
     */
    public SearchClsLogResponse SearchClsLog(SearchClsLogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SearchClsLog", SearchClsLogResponse.class);
    }

    /**
     *从指定云开发环境中解绑已绑定的外部云存储源。解绑后，该环境将不再关联外部 存储源，云存储功能恢复为未绑定状态。
解绑操作仅移除 CloudBase 侧的绑定关系，不会删除桶本身及桶内数据，桶仍由用户自行管理。

注意⚠️
解绑之后，会导致云存储不可用，请谨慎操作。
     * @param req UnbindStorageSourceRequest
     * @return UnbindStorageSourceResponse
     * @throws TencentCloudSDKException
     */
    public UnbindStorageSourceResponse UnbindStorageSource(UnbindStorageSourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UnbindStorageSource", UnbindStorageSourceResponse.class);
    }

    /**
     *更新 AI 模型配置分组。支持修改分组的模型列表、服务地址、访问密钥、备注及启用状态。

不同分组类型支持的更新操作如下：
自定义类型（custom）：可更新模型服务地址（BaseUrl）、访问密钥（Secret）、模型列表及分组备注。
内置类型（builtin）：默认由云开发平台统一管理服务地址和密钥。若同时传入自定义 BaseURL 和 Secret，该分组将自动转换为自定义类型（custom），后续使用用户自行提供的服务地址和访问密钥，平台不再托管其凭证。

分组类型转换说明:
调用本接口时，可通过传入 BaseURL 与 Secret 参数触发分组类型的自动转换，规则如下：
(1) builtin → custom（内置转自定义）
当分组当前类型（Type）为 builtin 时，若请求中同时传入有效的 BaseURL（非 http://default.tcb）和 Secret，系统将自动将该分组转换为自定义类型（Type = custom）。转换后，平台不再托管该分组的服务地址和访问密钥，后续将使用用户自行提供的 BaseUrl 与 Secret 对模型服务发起请求。

(2) custom → builtin（自定义恢复内置托管）
仅当分组的原始类型（OriginType）为 builtin 时，支持将分组恢复为内置托管类型。将 BaseUrl 传入固定值 http://default.tcb，且不传入 Secret，系统将自动将该分组转换回内置托管类型（Type = builtin），平台重新接管其服务地址和访问密钥。
若 OriginType 为 CUSTOM（即用户通过 [CreateAIModel](https://cloud.tencent.com/document/product/876/131320) 接口自行创建的自定义分组），不支持恢复为内置托管类型。

更新成功后，可通过 [DescribeAIModels](https://cloud.tencent.com/document/product/876/131318) 接口查询最新分组配置。
     * @param req UpdateAIModelRequest
     * @return UpdateAIModelResponse
     * @throws TencentCloudSDKException
     */
    public UpdateAIModelResponse UpdateAIModel(UpdateAIModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateAIModel", UpdateAIModelResponse.class);
    }

    /**
     *更新云函数代码
     * @param req UpdateFunctionCodeRequest
     * @return UpdateFunctionCodeResponse
     * @throws TencentCloudSDKException
     */
    public UpdateFunctionCodeResponse UpdateFunctionCode(UpdateFunctionCodeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateFunctionCode", UpdateFunctionCodeResponse.class);
    }

    /**
     *该接口根据传入参数更新函数配置。
     * @param req UpdateFunctionConfigurationRequest
     * @return UpdateFunctionConfigurationResponse
     * @throws TencentCloudSDKException
     */
    public UpdateFunctionConfigurationResponse UpdateFunctionConfiguration(UpdateFunctionConfigurationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateFunctionConfiguration", UpdateFunctionConfigurationResponse.class);
    }

    /**
     *本接口(UpdateTable)用于修改文档型数据库表信息，当前可以支持创建和删除索引。
     * @param req UpdateTableRequest
     * @return UpdateTableResponse
     * @throws TencentCloudSDKException
     */
    public UpdateTableResponse UpdateTable(UpdateTableRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateTable", UpdateTableResponse.class);
    }

    /**
     *本接口（UpgradePGInstanceToDedicated）用于共享PG升级独享PG。
     * @param req UpgradePGInstanceToDedicatedRequest
     * @return UpgradePGInstanceToDedicatedResponse
     * @throws TencentCloudSDKException
     */
    public UpgradePGInstanceToDedicatedResponse UpgradePGInstanceToDedicated(UpgradePGInstanceToDedicatedRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpgradePGInstanceToDedicated", UpgradePGInstanceToDedicatedResponse.class);
    }

    /**
     *覆盖的校验项包括：
1. Ownership：域名所有权（TXT/CNAME 记录）；
2. Cert：证书与域名匹配（CertId 为空时跳过）；
3. Quota：环境下域名/路径数量配额；
4. RouteConflict：同域名下路由路径冲突；
5. DomainConflict：域名被其他环境占用；
6. InternalAccount：内部域名且非内部账号；
7. Blacklist：域名黑名单；
8. CDNResource：AccessType=CDN 时 CDN 资源存在性 / 状态（含 ICP 未备案提示）；
9. EO：AccessType=EO 时 EdgeOne 侧域名冲突 / 备案 / 归属权预检。

使用方式：
- 调用本接口前置校验，若 Passed=true 表示所有启用检查项均通过，可继续调用 CreateHTTPServiceRoute 正式创建；
- 若 Passed=false，前端应根据各 CheckItem 的 Code 精确渲染对应的错误提示与用户操作指引（如 DNS 归属权配置、ICP 备案指引等），用户修正参数后可重复调用本接口，直到通过后再进行创建。

注意：本接口为只读 dry-run 操作，不落库、不创建任何资源，仅返回各项检查的详细结果。本接口通过不代表 CreateHTTPServiceRoute 必然成功（例如证书运行时状态、并发抢占等仍需创建时最终判定），但本接口不通过则 CreateHTTPServiceRoute 必然不通过。
     * @param req VerifyHTTPServiceRouteRequest
     * @return VerifyHTTPServiceRouteResponse
     * @throws TencentCloudSDKException
     */
    public VerifyHTTPServiceRouteResponse VerifyHTTPServiceRoute(VerifyHTTPServiceRouteRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "VerifyHTTPServiceRoute", VerifyHTTPServiceRouteResponse.class);
    }

    /**
     *本接口VerifyPlatformHTTPServiceRoute用于前置校验平台版HTTP访问服务域名或者路由。覆盖的校验项包括：
1. Ownership：域名所有权（TXT/CNAME 记录）；
2. Cert：证书与域名匹配（CertId 为空时跳过）；
3. Quota：环境下域名/路径数量配额；
4. RouteConflict：同域名下路由路径冲突；
5. DomainConflict：域名被其他环境占用；
6. InternalAccount：内部域名且非内部账号；
7. Blacklist：域名黑名单；
8. CDNResource：AccessType=CDN 时 CDN 资源存在性 / 状态（含 ICP 未备案提示）；
9. EO：AccessType=EO 时 EdgeOne 侧域名冲突 / 备案 / 归属权预检。

使用方式：
- 调用本接口前置校验，若 Passed=true 表示所有启用检查项均通过，可继续调用 CreateHTTPServiceRoute 正式创建；
- 若 Passed=false，前端应根据各 CheckItem 的 Code 精确渲染对应的错误提示与用户操作指引（如 DNS 归属权配置、ICP 备案指引等），用户修正参数后可重复调用本接口，直到通过后再进行创建。

注意：本接口为只读 dry-run 操作，不落库、不创建任何资源，仅返回各项检查的详细结果。本接口通过不代表 CreateHTTPServiceRoute 必然成功（例如证书运行时状态、并发抢占等仍需创建时最终判定），但本接口不通过则 CreateHTTPServiceRoute 必然不通过。
     * @param req VerifyPlatformHTTPServiceRouteRequest
     * @return VerifyPlatformHTTPServiceRouteResponse
     * @throws TencentCloudSDKException
     */
    public VerifyPlatformHTTPServiceRouteResponse VerifyPlatformHTTPServiceRoute(VerifyPlatformHTTPServiceRouteRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "VerifyPlatformHTTPServiceRoute", VerifyPlatformHTTPServiceRouteResponse.class);
    }

}
