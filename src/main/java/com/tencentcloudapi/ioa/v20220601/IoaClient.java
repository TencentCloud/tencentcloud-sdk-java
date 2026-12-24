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
package com.tencentcloudapi.ioa.v20220601;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.ioa.v20220601.models.*;

public class IoaClient extends AbstractClient{
    private static String endpoint = "ioa.tencentcloudapi.com";
    private static String service = "ioa";
    private static String version = "2022-06-01";

    public IoaClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public IoaClient(Credential credential, String region, ClientProfile profile) {
        super(IoaClient.endpoint, IoaClient.version, credential, region, profile);
    }

    /**
     *saas版本，创建/修改业务资源后，调用绑定连接器接口，私有化调用path为：capi/GatewayResource/BindBusinessResourceConnectorGroup
     * @param req BindBusinessResourceConnectorGroupRequest
     * @return BindBusinessResourceConnectorGroupResponse
     * @throws TencentCloudSDKException
     */
    public BindBusinessResourceConnectorGroupResponse BindBusinessResourceConnectorGroup(BindBusinessResourceConnectorGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BindBusinessResourceConnectorGroup", BindBusinessResourceConnectorGroupResponse.class);
    }

    /**
     *关联账户到虚拟组上，支持批量，私有化调用path为：capi/Assets/BindVirtualAccount，从7.x版本开始支持
     * @param req BindVirtualAccountsRequest
     * @return BindVirtualAccountsResponse
     * @throws TencentCloudSDKException
     */
    public BindVirtualAccountsResponse BindVirtualAccounts(BindVirtualAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BindVirtualAccounts", BindVirtualAccountsResponse.class);
    }

    /**
     *创建业务资源，会对一些必填参数进行校验和参数合法性校验，创建业务资源时，先调用下校验相同业务资源接口，看资源是不是有冲突。创建时也会做校验，但没有返回对应的异常信息
     * @param req CreateBusinessResourceRequest
     * @return CreateBusinessResourceResponse
     * @throws TencentCloudSDKException
     */
    public CreateBusinessResourceResponse CreateBusinessResource(CreateBusinessResourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateBusinessResource", CreateBusinessResourceResponse.class);
    }

    /**
     *创建企业目录配置
     * @param req CreateCompanyDirectoryConfigRequest
     * @return CreateCompanyDirectoryConfigResponse
     * @throws TencentCloudSDKException
     */
    public CreateCompanyDirectoryConfigResponse CreateCompanyDirectoryConfig(CreateCompanyDirectoryConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCompanyDirectoryConfig", CreateCompanyDirectoryConfigResponse.class);
    }

    /**
     *创建文件鉴定任务，私有化调用path为：capi/DlpOpenApi/CreateDLPFileDetectTask
     * @param req CreateDLPFileDetectTaskRequest
     * @return CreateDLPFileDetectTaskResponse
     * @throws TencentCloudSDKException
     */
    public CreateDLPFileDetectTaskResponse CreateDLPFileDetectTask(CreateDLPFileDetectTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateDLPFileDetectTask", CreateDLPFileDetectTaskResponse.class);
    }

    /**
     *提交送检任务
     * @param req CreateDLPFileDetectionTaskRequest
     * @return CreateDLPFileDetectionTaskResponse
     * @throws TencentCloudSDKException
     */
    public CreateDLPFileDetectionTaskResponse CreateDLPFileDetectionTask(CreateDLPFileDetectionTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateDLPFileDetectionTask", CreateDLPFileDetectionTaskResponse.class);
    }

    /**
     *创建获取终端进程网络服务信息任务，私有化调用path为：capi/Assets/Device/DescribeDeviceInfo
     * @param req CreateDeviceTaskRequest
     * @return CreateDeviceTaskResponse
     * @throws TencentCloudSDKException
     */
    public CreateDeviceTaskResponse CreateDeviceTask(CreateDeviceTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateDeviceTask", CreateDeviceTaskResponse.class);
    }

    /**
     *创建终端自定义分组，私有化调用path为：/capi/Assets/Device/CreateDeviceVirtualGroup
     * @param req CreateDeviceVirtualGroupRequest
     * @return CreateDeviceVirtualGroupResponse
     * @throws TencentCloudSDKException
     */
    public CreateDeviceVirtualGroupResponse CreateDeviceVirtualGroup(CreateDeviceVirtualGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateDeviceVirtualGroup", CreateDeviceVirtualGroupResponse.class);
    }

    /**
     *创建网络设备
     * @param req CreateINacNetDevRequest
     * @return CreateINacNetDevResponse
     * @throws TencentCloudSDKException
     */
    public CreateINacNetDevResponse CreateINacNetDev(CreateINacNetDevRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateINacNetDev", CreateINacNetDevResponse.class);
    }

    /**
     *生成特权码，私有化调用path为：capi/Assets/Device/CreatePrivilegeCode，生成的特权码、卸载码，仅对该设备当天有效
     * @param req CreatePrivilegeCodeRequest
     * @return CreatePrivilegeCodeResponse
     * @throws TencentCloudSDKException
     */
    public CreatePrivilegeCodeResponse CreatePrivilegeCode(CreatePrivilegeCodeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreatePrivilegeCode", CreatePrivilegeCodeResponse.class);
    }

    /**
     *管理员在目录管理页面删除一个分组，私有化调用path为：capi/Assets/DeleteAccountGroup
     * @param req DeleteAccountGroupRequest
     * @return DeleteAccountGroupResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAccountGroupResponse DeleteAccountGroup(DeleteAccountGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAccountGroup", DeleteAccountGroupResponse.class);
    }

    /**
     *删除账户组资源授权，私有化调用path为：capi/NGN/DeleteAccountGroupResources
     * @param req DeleteAccountGroupResourcesRequest
     * @return DeleteAccountGroupResourcesResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAccountGroupResourcesResponse DeleteAccountGroupResources(DeleteAccountGroupResourcesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAccountGroupResources", DeleteAccountGroupResourcesResponse.class);
    }

    /**
     *删除对应的业务资源，会进行权限校验,私有化调用path为：capi/GatewayResource/DeleteBusinessResource
     * @param req DeleteBusinessResourceRequest
     * @return DeleteBusinessResourceResponse
     * @throws TencentCloudSDKException
     */
    public DeleteBusinessResourceResponse DeleteBusinessResource(DeleteBusinessResourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteBusinessResource", DeleteBusinessResourceResponse.class);
    }

    /**
     *删除转发服务器，私有化调用path为：capi/LogCenter/DeliveryLog/DeleteDeliveryServer
     * @param req DeleteDeliveryServerRequest
     * @return DeleteDeliveryServerResponse
     * @throws TencentCloudSDKException
     */
    public DeleteDeliveryServerResponse DeleteDeliveryServer(DeleteDeliveryServerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteDeliveryServer", DeleteDeliveryServerResponse.class);
    }

    /**
     *删除转发策略，私有化调用path为：capi/LogCenter/DeliveryLog/DeleteDeliveryStrategy
     * @param req DeleteDeliveryStrategyRequest
     * @return DeleteDeliveryStrategyResponse
     * @throws TencentCloudSDKException
     */
    public DeleteDeliveryStrategyResponse DeleteDeliveryStrategy(DeleteDeliveryStrategyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteDeliveryStrategy", DeleteDeliveryStrategyResponse.class);
    }

    /**
     *删除终端自定义分组，私有化调用path为：/capi/Assets/Device/DeleteDeviceVirtualGroup
     * @param req DeleteDeviceVirtualGroupRequest
     * @return DeleteDeviceVirtualGroupResponse
     * @throws TencentCloudSDKException
     */
    public DeleteDeviceVirtualGroupResponse DeleteDeviceVirtualGroup(DeleteDeviceVirtualGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteDeviceVirtualGroup", DeleteDeviceVirtualGroupResponse.class);
    }

    /**
     *删除网络设备
     * @param req DeleteINacNetDevRequest
     * @return DeleteINacNetDevResponse
     * @throws TencentCloudSDKException
     */
    public DeleteINacNetDevResponse DeleteINacNetDev(DeleteINacNetDevRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteINacNetDev", DeleteINacNetDevResponse.class);
    }

    /**
     *以分页的方式查询账号分组列表
     * @param req DescribeAccountGroupsRequest
     * @return DescribeAccountGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAccountGroupsResponse DescribeAccountGroups(DescribeAccountGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAccountGroups", DescribeAccountGroupsResponse.class);
    }

    /**
     *列表账户虚拟组，支持分页，名称搜索，私有化调用path为：capi/Assets/DescribeAccountVirtualGroups，从7.x版本开始支持
     * @param req DescribeAccountVirtualGroupsRequest
     * @return DescribeAccountVirtualGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAccountVirtualGroupsResponse DescribeAccountVirtualGroups(DescribeAccountVirtualGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAccountVirtualGroups", DescribeAccountVirtualGroupsResponse.class);
    }

    /**
     *聚合的分类软件列表
     * @param req DescribeAggrSoftCategorySoftListRequest
     * @return DescribeAggrSoftCategorySoftListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAggrSoftCategorySoftListResponse DescribeAggrSoftCategorySoftList(DescribeAggrSoftCategorySoftListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAggrSoftCategorySoftList", DescribeAggrSoftCategorySoftListResponse.class);
    }

    /**
     *聚合的软件详情
     * @param req DescribeAggrSoftDetailRequest
     * @return DescribeAggrSoftDetailResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAggrSoftDetailResponse DescribeAggrSoftDetail(DescribeAggrSoftDetailRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAggrSoftDetail", DescribeAggrSoftDetailResponse.class);
    }

    /**
     *聚合软件的已安装终端列表
     * @param req DescribeAggrSoftDeviceListRequest
     * @return DescribeAggrSoftDeviceListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeAggrSoftDeviceListResponse DescribeAggrSoftDeviceList(DescribeAggrSoftDeviceListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeAggrSoftDeviceList", DescribeAggrSoftDeviceListResponse.class);
    }

    /**
     *获取业务资源列表
     * @param req DescribeBusinessResourcesRequest
     * @return DescribeBusinessResourcesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeBusinessResourcesResponse DescribeBusinessResources(DescribeBusinessResourcesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeBusinessResources", DescribeBusinessResourcesResponse.class);
    }

    /**
     *获取企业目录配置
     * @param req DescribeCompanyDirectoryConfigRequest
     * @return DescribeCompanyDirectoryConfigResponse
     * @throws TencentCloudSDKException
     */
    public DescribeCompanyDirectoryConfigResponse DescribeCompanyDirectoryConfig(DescribeCompanyDirectoryConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeCompanyDirectoryConfig", DescribeCompanyDirectoryConfigResponse.class);
    }

    /**
     *查询边缘节点分组，私有化调用path为：capi/Connectors/DescribeDLPEdgeNodeGroups
     * @param req DescribeDLPEdgeNodeGroupsRequest
     * @return DescribeDLPEdgeNodeGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDLPEdgeNodeGroupsResponse DescribeDLPEdgeNodeGroups(DescribeDLPEdgeNodeGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDLPEdgeNodeGroups", DescribeDLPEdgeNodeGroupsResponse.class);
    }

    /**
     *查询边缘节点列表，私有化调用path为：capi/DlpOpenApi/DescribeDLPEdgeNodes
     * @param req DescribeDLPEdgeNodesRequest
     * @return DescribeDLPEdgeNodesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDLPEdgeNodesResponse DescribeDLPEdgeNodes(DescribeDLPEdgeNodesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDLPEdgeNodes", DescribeDLPEdgeNodesResponse.class);
    }

    /**
     *webservice查询文件检测结果
     * @param req DescribeDLPFileDetectResultRequest
     * @return DescribeDLPFileDetectResultResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDLPFileDetectResultResponse DescribeDLPFileDetectResult(DescribeDLPFileDetectResultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDLPFileDetectResult", DescribeDLPFileDetectResultResponse.class);
    }

    /**
     *查询文件鉴定任务结果
     * @param req DescribeDLPFileDetectTaskResultRequest
     * @return DescribeDLPFileDetectTaskResultResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDLPFileDetectTaskResultResponse DescribeDLPFileDetectTaskResult(DescribeDLPFileDetectTaskResultRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDLPFileDetectTaskResult", DescribeDLPFileDetectTaskResultResponse.class);
    }

    /**
     *转发服务器详情，私有化调用path为：capi/LogCenter/DescribeDeliveryServer
     * @param req DescribeDeliveryServerRequest
     * @return DescribeDeliveryServerResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDeliveryServerResponse DescribeDeliveryServer(DescribeDeliveryServerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDeliveryServer", DescribeDeliveryServerResponse.class);
    }

    /**
     *转发策略详情，私有化调用path为：capi/LogCenter/DeliveryLog/DescribeDeliveryStrategy
     * @param req DescribeDeliveryStrategyRequest
     * @return DescribeDeliveryStrategyResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDeliveryStrategyResponse DescribeDeliveryStrategy(DescribeDeliveryStrategyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDeliveryStrategy", DescribeDeliveryStrategyResponse.class);
    }

    /**
     *查询设备组子分组详情，私有化调用path为：capi/Assets/Device/DescribeDeviceChildGroups
     * @param req DescribeDeviceChildGroupsRequest
     * @return DescribeDeviceChildGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDeviceChildGroupsResponse DescribeDeviceChildGroups(DescribeDeviceChildGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDeviceChildGroups", DescribeDeviceChildGroupsResponse.class);
    }

    /**
     *不使用了

基于软件查看终端详情列表,私有化调用path为：capi/Software/DescribeDeviceDetailList
     * @param req DescribeDeviceDetailListRequest
     * @return DescribeDeviceDetailListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDeviceDetailListResponse DescribeDeviceDetailList(DescribeDeviceDetailListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDeviceDetailList", DescribeDeviceDetailListResponse.class);
    }

    /**
     *查询满足条件的查询终端硬件信息列表，私有化调用path为：/capi/Assets/Device/DescribeDeviceHardwareInfoList
     * @param req DescribeDeviceHardwareInfoListRequest
     * @return DescribeDeviceHardwareInfoListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDeviceHardwareInfoListResponse DescribeDeviceHardwareInfoList(DescribeDeviceHardwareInfoListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDeviceHardwareInfoList", DescribeDeviceHardwareInfoListResponse.class);
    }

    /**
     *获取终端进程网络服务信息，私有化调用path为：capi/Assets/Device/DescribeDeviceInfo
     * @param req DescribeDeviceInfoRequest
     * @return DescribeDeviceInfoResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDeviceInfoResponse DescribeDeviceInfo(DescribeDeviceInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDeviceInfo", DescribeDeviceInfoResponse.class);
    }

    /**
     *查询指定终端的病毒库版本、漏洞库版本、系统修复引擎版本、防火墙状态和实时防护状态
     * @param req DescribeDeviceSecurityInfoRequest
     * @return DescribeDeviceSecurityInfoResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDeviceSecurityInfoResponse DescribeDeviceSecurityInfo(DescribeDeviceSecurityInfoRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDeviceSecurityInfo", DescribeDeviceSecurityInfoResponse.class);
    }

    /**
     *查询终端自定义分组列表，私有化调用path为：/capi/Assets/Device/DescribeDeviceVirtualGroups
     * @param req DescribeDeviceVirtualGroupsRequest
     * @return DescribeDeviceVirtualGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDeviceVirtualGroupsResponse DescribeDeviceVirtualGroups(DescribeDeviceVirtualGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDeviceVirtualGroups", DescribeDeviceVirtualGroupsResponse.class);
    }

    /**
     *查询满足条件的终端数据详情，私有化调用path为：/capi/Assets/Device/DescribeDevices
     * @param req DescribeDevicesRequest
     * @return DescribeDevicesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDevicesResponse DescribeDevices(DescribeDevicesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDevices", DescribeDevicesResponse.class);
    }

    /**
     *列表账户组直接关联的资源，私有化调用path为：capi/NGN/DescribeDirectAccountGroupResources
     * @param req DescribeDirectAccountGroupResourcesRequest
     * @return DescribeDirectAccountGroupResourcesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDirectAccountGroupResourcesResponse DescribeDirectAccountGroupResources(DescribeDirectAccountGroupResourcesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDirectAccountGroupResources", DescribeDirectAccountGroupResourcesResponse.class);
    }

    /**
     *获取网络设备列表
     * @param req DescribeINacNetDeviceListRequest
     * @return DescribeINacNetDeviceListResponse
     * @throws TencentCloudSDKException
     */
    public DescribeINacNetDeviceListResponse DescribeINacNetDeviceList(DescribeINacNetDeviceListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeINacNetDeviceList", DescribeINacNetDeviceListResponse.class);
    }

    /**
     *获取账号列表，支持分页，模糊搜索，私有化调用path为：/capi/Assets/Account/DescribeLocalAccounts
     * @param req DescribeLocalAccountsRequest
     * @return DescribeLocalAccountsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeLocalAccountsResponse DescribeLocalAccounts(DescribeLocalAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeLocalAccounts", DescribeLocalAccountsResponse.class);
    }

    /**
     *查询终端描述字段数据,私有化调用path为：capi/Assets/Device/DescribeProfileFieldsMenu
     * @param req DescribeProfileFieldsMenuRequest
     * @return DescribeProfileFieldsMenuResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProfileFieldsMenuResponse DescribeProfileFieldsMenu(DescribeProfileFieldsMenuRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProfileFieldsMenu", DescribeProfileFieldsMenuResponse.class);
    }

    /**
     *获取用于RSA加密的公钥，对敏感数据进行加密传输。
     * @param req DescribePublicEncryptKeyRequest
     * @return DescribePublicEncryptKeyResponse
     * @throws TencentCloudSDKException
     */
    public DescribePublicEncryptKeyResponse DescribePublicEncryptKey(DescribePublicEncryptKeyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribePublicEncryptKey", DescribePublicEncryptKeyResponse.class);
    }

    /**
     *列表账户组直接关联的资源，私有化调用path为：capi/NGN/DescribeResourceGrantedAccounts
     * @param req DescribeResourceGrantedAccountGroupsRequest
     * @return DescribeResourceGrantedAccountGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourceGrantedAccountGroupsResponse DescribeResourceGrantedAccountGroups(DescribeResourceGrantedAccountGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourceGrantedAccountGroups", DescribeResourceGrantedAccountGroupsResponse.class);
    }

    /**
     *列表账户组直接关联的资源，私有化调用path为：capi/NGN/DescribeResourceGrantedAccounts
     * @param req DescribeResourceGrantedAccountsRequest
     * @return DescribeResourceGrantedAccountsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourceGrantedAccountsResponse DescribeResourceGrantedAccounts(DescribeResourceGrantedAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourceGrantedAccounts", DescribeResourceGrantedAccountsResponse.class);
    }

    /**
     *列表账户组直接关联的资源，私有化调用path为：capi/NGN/DescribeResourceGrantedVirtualGroups
     * @param req DescribeResourceGrantedVirtualGroupsRequest
     * @return DescribeResourceGrantedVirtualGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourceGrantedVirtualGroupsResponse DescribeResourceGrantedVirtualGroups(DescribeResourceGrantedVirtualGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourceGrantedVirtualGroups", DescribeResourceGrantedVirtualGroupsResponse.class);
    }

    /**
     *查询账号根分组详情。对应“用户与授权管理”里内置不可见的全网根账号组，所有新建的目录，都挂在该全网根账号组下。
     * @param req DescribeRootAccountGroupRequest
     * @return DescribeRootAccountGroupResponse
     * @throws TencentCloudSDKException
     */
    public DescribeRootAccountGroupResponse DescribeRootAccountGroup(DescribeRootAccountGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeRootAccountGroup", DescribeRootAccountGroupResponse.class);
    }

    /**
     *查看终端树下的软件列表,私有化调用path为：capi/Software/DescribeSoftCensusListByDevice
     * @param req DescribeSoftCensusListByDeviceRequest
     * @return DescribeSoftCensusListByDeviceResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSoftCensusListByDeviceResponse DescribeSoftCensusListByDevice(DescribeSoftCensusListByDeviceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSoftCensusListByDevice", DescribeSoftCensusListByDeviceResponse.class);
    }

    /**
     *查看指定终端的软件详情列表,私有化调用path为：capi/Software/DescribeSoftwareInformation
     * @param req DescribeSoftwareInformationRequest
     * @return DescribeSoftwareInformationResponse
     * @throws TencentCloudSDKException
     */
    public DescribeSoftwareInformationResponse DescribeSoftwareInformation(DescribeSoftwareInformationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeSoftwareInformation", DescribeSoftwareInformationResponse.class);
    }

    /**
     *列表虚拟组的账户
     * @param req DescribeVirtualAccountsRequest
     * @return DescribeVirtualAccountsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeVirtualAccountsResponse DescribeVirtualAccounts(DescribeVirtualAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeVirtualAccounts", DescribeVirtualAccountsResponse.class);
    }

    /**
     *展示自定义分组终端列表，私有化调用path为：/capi/Assets/DescribeVirtualDevices
     * @param req DescribeVirtualDevicesRequest
     * @return DescribeVirtualDevicesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeVirtualDevicesResponse DescribeVirtualDevices(DescribeVirtualDevicesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeVirtualDevices", DescribeVirtualDevicesResponse.class);
    }

    /**
     *创建终端导出任务，私有化调用path为：capi/Assets/Device/ExportDeviceDownloadTask
     * @param req ExportDeviceDownloadTaskRequest
     * @return ExportDeviceDownloadTaskResponse
     * @throws TencentCloudSDKException
     */
    public ExportDeviceDownloadTaskResponse ExportDeviceDownloadTask(ExportDeviceDownloadTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ExportDeviceDownloadTask", ExportDeviceDownloadTaskResponse.class);
    }

    /**
     *导出基于指定终端查看软件信息详情列表查询,私有化调用path为：capi/Software/ExportSoftwareInformationList
     * @param req ExportSoftwareInformationListRequest
     * @return ExportSoftwareInformationListResponse
     * @throws TencentCloudSDKException
     */
    public ExportSoftwareInformationListResponse ExportSoftwareInformationList(ExportSoftwareInformationListRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ExportSoftwareInformationList", ExportSoftwareInformationListResponse.class);
    }

    /**
     *添加资源授权到账号组
     * @param req GrantResourcesByAccountGroupsRequest
     * @return GrantResourcesByAccountGroupsResponse
     * @throws TencentCloudSDKException
     */
    public GrantResourcesByAccountGroupsResponse GrantResourcesByAccountGroups(GrantResourcesByAccountGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GrantResourcesByAccountGroups", GrantResourcesByAccountGroupsResponse.class);
    }

    /**
     *添加资源授权到账号组
     * @param req GrantResourcesByAccountsRequest
     * @return GrantResourcesByAccountsResponse
     * @throws TencentCloudSDKException
     */
    public GrantResourcesByAccountsResponse GrantResourcesByAccounts(GrantResourcesByAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GrantResourcesByAccounts", GrantResourcesByAccountsResponse.class);
    }

    /**
     *添加资源授权到账号组
     * @param req GrantResourcesByVirtualGroupsRequest
     * @return GrantResourcesByVirtualGroupsResponse
     * @throws TencentCloudSDKException
     */
    public GrantResourcesByVirtualGroupsResponse GrantResourcesByVirtualGroups(GrantResourcesByVirtualGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GrantResourcesByVirtualGroups", GrantResourcesByVirtualGroupsResponse.class);
    }

    /**
     *修改业务资源，会对一些必填参数进行校验和参数合法性校验，修改业务资源时，先调用下校验相同业务资源接口，看资源是不是有冲突。修改时也会做校验，但没有返回对应的异常信息
     * @param req ModifyBusinessResourceRequest
     * @return ModifyBusinessResourceResponse
     * @throws TencentCloudSDKException
     */
    public ModifyBusinessResourceResponse ModifyBusinessResource(ModifyBusinessResourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyBusinessResource", ModifyBusinessResourceResponse.class);
    }

    /**
     *编辑企业目录配置
     * @param req ModifyCompanyDirectoryConfigRequest
     * @return ModifyCompanyDirectoryConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifyCompanyDirectoryConfigResponse ModifyCompanyDirectoryConfig(ModifyCompanyDirectoryConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyCompanyDirectoryConfig", ModifyCompanyDirectoryConfigResponse.class);
    }

    /**
     *创建或编辑日志转发服务器，私有化调用path为：capi/LogCenter/DeliveryLog/ModifyDeliveryServer
     * @param req ModifyDeliveryServerRequest
     * @return ModifyDeliveryServerResponse
     * @throws TencentCloudSDKException
     */
    public ModifyDeliveryServerResponse ModifyDeliveryServer(ModifyDeliveryServerRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyDeliveryServer", ModifyDeliveryServerResponse.class);
    }

    /**
     *创建或编辑日志转发策略，私有化调用path为：capi/LogCenter/DeliveryLog/ModifyDeliveryStrategy
     * @param req ModifyDeliveryStrategyRequest
     * @return ModifyDeliveryStrategyResponse
     * @throws TencentCloudSDKException
     */
    public ModifyDeliveryStrategyResponse ModifyDeliveryStrategy(ModifyDeliveryStrategyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyDeliveryStrategy", ModifyDeliveryStrategyResponse.class);
    }

    /**
     *给接入设备加黑加白,私有化调用path为：capi/NGN/ModifyDeviceTrustStatus
     * @param req ModifyDeviceTrustStatusRequest
     * @return ModifyDeviceTrustStatusResponse
     * @throws TencentCloudSDKException
     */
    public ModifyDeviceTrustStatusResponse ModifyDeviceTrustStatus(ModifyDeviceTrustStatusRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyDeviceTrustStatus", ModifyDeviceTrustStatusResponse.class);
    }

    /**
     *修改网络设备配置
     * @param req ModifyINacNetDevConfigRequest
     * @return ModifyINacNetDevConfigResponse
     * @throws TencentCloudSDKException
     */
    public ModifyINacNetDevConfigResponse ModifyINacNetDevConfig(ModifyINacNetDevConfigRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyINacNetDevConfig", ModifyINacNetDevConfigResponse.class);
    }

    /**
     *终端自定义分组批量增减终端，私有化调用path为：/capi/Assets/Device/ModifyVirtualDeviceGroups
     * @param req ModifyVirtualDeviceGroupsRequest
     * @return ModifyVirtualDeviceGroupsResponse
     * @throws TencentCloudSDKException
     */
    public ModifyVirtualDeviceGroupsResponse ModifyVirtualDeviceGroups(ModifyVirtualDeviceGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyVirtualDeviceGroups", ModifyVirtualDeviceGroupsResponse.class);
    }

    /**
     *取消关联账户到虚拟组上，支持批量，私有化调用path为：capi/Assets/UnbindVirtualAccount，从7.x版本开始支持
     * @param req UnbindVirtualAccountsRequest
     * @return UnbindVirtualAccountsResponse
     * @throws TencentCloudSDKException
     */
    public UnbindVirtualAccountsResponse UnbindVirtualAccounts(UnbindVirtualAccountsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UnbindVirtualAccounts", UnbindVirtualAccountsResponse.class);
    }

}
