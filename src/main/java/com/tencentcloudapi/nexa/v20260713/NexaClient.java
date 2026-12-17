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
package com.tencentcloudapi.nexa.v20260713;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.nexa.v20260713.models.*;

public class NexaClient extends AbstractClient{
    private static String endpoint = "nexa.tencentcloudapi.com";
    private static String service = "nexa";
    private static String version = "2026-07-13";

    public NexaClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public NexaClient(Credential credential, String region, ClientProfile profile) {
        super(NexaClient.endpoint, NexaClient.version, credential, region, profile);
    }

    /**
     *<p>在指定实例上创建数据库账号。账号在实例当前运行的数据面节点上执行创建，创建成功后自动授予全局全部权限（GRANT ALL PRIVILEGES ON *.*.*）；实例未运行到可连接状态或节点不可达时创建失败；同名同可登录主机（Host）的账号已存在时返回 InvalidParameterValue.AccountExists</p>
     * @param req CreateInstanceAccountRequest
     * @return CreateInstanceAccountResponse
     * @throws TencentCloudSDKException
     */
    public CreateInstanceAccountResponse CreateInstanceAccount(CreateInstanceAccountRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateInstanceAccount", CreateInstanceAccountResponse.class);
    }

    /**
     *<p>在指定地域与可用区下新开一套 Nexa 实例，异步执行：调用成功后立即返回实例ID列表与流程ID，实例状态置为 creating，资源创建、组件部署与初始化由后台流程完成，可调用 DescribeInstances 或 DescribeInstanceDetail 按 InstanceId 轮询直至 running。支持在创建时一并开通搜索引擎、分析引擎、宽表引擎、NTS 传输服务与 AI 计算引擎，并可启用 GooseFS 缓存加速。地域与可用区需为已开放售卖的组合（见 DescribeSaleInfo），Cpu 与 Memory 需命中 DescribeSpecs 返回的售卖档位。当前版本一次请求只创建一个实例。</p>
     * @param req CreateInstancesRequest
     * @return CreateInstancesResponse
     * @throws TencentCloudSDKException
     */
    public CreateInstancesResponse CreateInstances(CreateInstancesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateInstances", CreateInstancesResponse.class);
    }

    /**
     *<p>查询指定实例下的数据库账号列表。不返回引擎内置账号（root、nexa）；支持按账号名精确筛选与分页，账号信息实时来自引擎</p>
     * @param req DescribeInstanceAccountsRequest
     * @return DescribeInstanceAccountsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceAccountsResponse DescribeInstanceAccounts(DescribeInstanceAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceAccounts", DescribeInstanceAccountsResponse.class);
    }

    /**
     *<p>查询实例各引擎的接入地址和开通状态，结果按 Nexa、Search、Analysis 和 WideTable 四个引擎分别返回。</p>
<ul>
  <li>Nexa 引擎固定返回 4 种连接方式。默认连接方式随实例创建开通，其余连接方式需调用 EnableInstanceConnection 接口开启。</li>
  <li>Search、Analysis 和 WideTable 引擎未启用或尚未建成时，对应的连接列表为空数组。</li>
</ul>
     * @param req DescribeInstanceConnectionRequest
     * @return DescribeInstanceConnectionResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceConnectionResponse DescribeInstanceConnection(DescribeInstanceConnectionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceConnection", DescribeInstanceConnectionResponse.class);
    }

    /**
     *<p>查询单个实例的详细信息，包括基础信息、规格、网络、各引擎配置、TDE 与 GooseFS 开关、当前状态可执行的操作，以及创建/更新/到期/隔离时间</p>
     * @param req DescribeInstanceDetailRequest
     * @return DescribeInstanceDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceDetailResponse DescribeInstanceDetail(DescribeInstanceDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceDetail", DescribeInstanceDetailResponse.class);
    }

    /**
     *<p>查询指定实例已启用的引擎配置，包括规格、节点数、内核版本、访问地址和创建时间。未启用的引擎不返回；宽表引擎未建成（creating 等中间态）时不返回</p>
     * @param req DescribeInstanceEnginesRequest
     * @return DescribeInstanceEnginesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceEnginesResponse DescribeInstanceEngines(DescribeInstanceEnginesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceEngines", DescribeInstanceEnginesResponse.class);
    }

    /**
     *<p>查询实例的 NTS 数据同步传输服务状态与规格。NTS 由 ntsmaster（固定 2 节点）与 nts 两个组件组成，两者共用一份 CPU/内存规格；未开启时 Status 为 disabled，规格与节点数均为 0</p>
     * @param req DescribeInstanceNTSRequest
     * @return DescribeInstanceNTSResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstanceNTSResponse DescribeInstanceNTS(DescribeInstanceNTSRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstanceNTS", DescribeInstanceNTSResponse.class);
    }

    /**
     *<p>查询当前账号（按 AppId 隔离）下的实例列表，支持按实例ID、实例名称、状态筛选，并支持分页与排序；不传 Status 时默认排除已销毁（destroyed）的实例。</p>
     * @param req DescribeInstancesRequest
     * @return DescribeInstancesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeInstancesResponse DescribeInstances(DescribeInstancesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeInstances", DescribeInstancesResponse.class);
    }

    /**
     *<p>查询当前支持售卖的地域和可用区信息，包括每个可用区支持的磁盘类型</p>
     * @param req DescribeSaleInfoRequest
     * @return DescribeSaleInfoResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSaleInfoResponse DescribeSaleInfo(DescribeSaleInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSaleInfo", DescribeSaleInfoResponse.class);
    }

    /**
     *<p>查询指定引擎在购买页可选的售卖规格，包括 CPU、内存、磁盘范围和节点数范围。宽表引擎（Engine=WideTable）的档位由上游 TDSQL-B 提供，查询依赖上游服务可用；其余引擎的档位由 Nexa 维护</p>
     * @param req DescribeSpecsRequest
     * @return DescribeSpecsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSpecsResponse DescribeSpecs(DescribeSpecsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSpecs", DescribeSpecsResponse.class);
    }

    /**
     *<p>查询当前可供购买和使用的内核版本列表。仅返回已开放使用且属于本产品的版本，新录入的版本排在前面</p>
     * @param req DescribeVersionsRequest
     * @return DescribeVersionsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeVersionsResponse DescribeVersions(DescribeVersionsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeVersions", DescribeVersionsResponse.class);
    }

    /**
     *<p>查询实例所带宽表引擎的详情，包括集群实例ID、连接地址、状态、规格与逐节点磁盘明细。宽表引擎由 Nexa 代持创建外部 TDSQL-B 集群，未启用或未建成时返回 Enabled=false 且其余字段为空值；上游 TDSQL-B 不可达时不报错，返回 UpstreamUnreachable=true，上游来源的字段为零值，本地字段仍可用</p>
     * @param req DescribeWideTableEngineRequest
     * @return DescribeWideTableEngineResponse
     * @throws TencentCloudSDKException
     */
    public DescribeWideTableEngineResponse DescribeWideTableEngine(DescribeWideTableEngineRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeWideTableEngine", DescribeWideTableEngineResponse.class);
    }

    /**
     *<p>销毁实例（批量）。对每个实例启动一个独立的异步销毁流程，流程内部调用云巢执行真实删除；调用成功即返回，实例状态随后收敛为 destroying → destroyed。销毁不可逆，数据按产品规则保留。当前实现注意：不存在的实例会被静默跳过且不报错，若没有任何实例启动销毁流程则返回空 FlowId；不校验实例当前状态，creating 中的实例也可发起销毁；批量时对实例ID排序去重后逐个启动，FlowId 为第一个实际启动成功的销毁流程ID，各实例进度请按 InstanceId 查询</p>
     * @param req DestroyInstancesRequest
     * @return DestroyInstancesResponse
     * @throws TencentCloudSDKException
     */
    public DestroyInstancesResponse DestroyInstances(DestroyInstancesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DestroyInstances", DestroyInstancesResponse.class);
    }

    /**
     *<p>隔离实例（批量）。把运行中的实例置为 isolated，隔离后实例不可访问但资源保留，可调用 ReleaseIsolatedInstances 解隔离。按状态 running 做条件更新：更新成功计入 SuccessInstanceIds；实例不存在、状态不是 running 或数据库报错均计入 FailedInstanceIds</p>
     * @param req IsolateInstancesRequest
     * @return IsolateInstancesResponse
     * @throws TencentCloudSDKException
     */
    public IsolateInstancesResponse IsolateInstances(IsolateInstancesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "IsolateInstances", IsolateInstancesResponse.class);
    }

    /**
     *<p>修改指定实例下某个数据库账号的密码，修改后旧密码立即失效。内置 root 账号不允许通过本接口改密；账号不存在时返回 ResourceNotFound.Account</p>
     * @param req ModifyInstanceAccountPasswordRequest
     * @return ModifyInstanceAccountPasswordResponse
     * @throws TencentCloudSDKException
     */
    public ModifyInstanceAccountPasswordResponse ModifyInstanceAccountPassword(ModifyInstanceAccountPasswordRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyInstanceAccountPassword", ModifyInstanceAccountPasswordResponse.class);
    }

    /**
     *<p>解隔离实例（批量）。把已隔离（isolated）的实例恢复为 running，恢复后实例重新可访问。按状态 isolated 做条件更新：更新成功计入 SuccessInstanceIds；实例不存在、状态不是 isolated 或数据库报错均计入 FailedInstanceIds</p>
     * @param req ReleaseIsolatedInstancesRequest
     * @return ReleaseIsolatedInstancesResponse
     * @throws TencentCloudSDKException
     */
    public ReleaseIsolatedInstancesResponse ReleaseIsolatedInstances(ReleaseIsolatedInstancesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ReleaseIsolatedInstances", ReleaseIsolatedInstancesResponse.class);
    }

}
