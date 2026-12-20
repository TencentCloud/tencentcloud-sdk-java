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
package com.tencentcloudapi.databuddy.v20260715;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.databuddy.v20260715.models.*;

public class DatabuddyClient extends AbstractClient{
    private static String endpoint = "databuddy.tencentcloudapi.com";
    private static String service = "databuddy";
    private static String version = "2026-07-15";

    public DatabuddyClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public DatabuddyClient(Credential credential, String region, ClientProfile profile) {
        super(DatabuddyClient.endpoint, DatabuddyClient.version, credential, region, profile);
    }

    /**
     *添加控制台用户，该接口为控制台级接口，仅支持在中心地域调用：国内站请传入 ap-guangzhou，国际站请传入 ap-singapore；其他地域调用将返回 UnsupportedRegion。
     * @param req AddConsoleUsersRequest
     * @return AddConsoleUsersResponse
     * @throws TencentCloudSDKException
     */
    public AddConsoleUsersResponse AddConsoleUsers(AddConsoleUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddConsoleUsers", AddConsoleUsersResponse.class);
    }

    /**
     *添加工作空间用户组
     * @param req AddWorkspaceGroupsRequest
     * @return AddWorkspaceGroupsResponse
     * @throws TencentCloudSDKException
     */
    public AddWorkspaceGroupsResponse AddWorkspaceGroups(AddWorkspaceGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddWorkspaceGroups", AddWorkspaceGroupsResponse.class);
    }

    /**
     *创建用户组
     * @param req AddWorkspaceUsersRequest
     * @return AddWorkspaceUsersResponse
     * @throws TencentCloudSDKException
     */
    public AddWorkspaceUsersResponse AddWorkspaceUsers(AddWorkspaceUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "AddWorkspaceUsers", AddWorkspaceUsersResponse.class);
    }

    /**
     *对多个资产批量打标，按资产维度独立处理，支持资产级标签和字段级标签同时更新。
     * @param req BatchAttachAssetTagRequest
     * @return BatchAttachAssetTagResponse
     * @throws TencentCloudSDKException
     */
    public BatchAttachAssetTagResponse BatchAttachAssetTag(BatchAttachAssetTagRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "BatchAttachAssetTag", BatchAttachAssetTagResponse.class);
    }

    /**
     *创建分析空间，可同时绑定 TABLE、SEMANTIC_MODEL、ENTITY、LOGICAL_VIEW 四类资源。后端会按资源类型校验 ResourceId 格式及上游资源有效性；创建成功后返回 AnalysisSpaceId。
     * @param req CreateAnalysisSpaceRequest
     * @return CreateAnalysisSpaceResponse
     * @throws TencentCloudSDKException
     */
    public CreateAnalysisSpaceResponse CreateAnalysisSpace(CreateAnalysisSpaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateAnalysisSpace", CreateAnalysisSpaceResponse.class);
    }

    /**
     *创建数据目录接口
     * @param req CreateCatalogRequest
     * @return CreateCatalogResponse
     * @throws TencentCloudSDKException
     */
    public CreateCatalogResponse CreateCatalog(CreateCatalogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCatalog", CreateCatalogResponse.class);
    }

    /**
     *创建计算资源
     * @param req CreateComputeRequest
     * @return CreateComputeResponse
     * @throws TencentCloudSDKException
     */
    public CreateComputeResponse CreateCompute(CreateComputeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateCompute", CreateComputeResponse.class);
    }

    /**
     *创建控制台用户组，该接口为控制台级接口，仅支持在中心地域调用：国内站请传入 ap-guangzhou，国际站请传入 ap-singapore；其他地域调用将返回 UnsupportedRegion。
     * @param req CreateConsoleGroupRequest
     * @return CreateConsoleGroupResponse
     * @throws TencentCloudSDKException
     */
    public CreateConsoleGroupResponse CreateConsoleGroup(CreateConsoleGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateConsoleGroup", CreateConsoleGroupResponse.class);
    }

    /**
     *创建实验。实验是 MLflow 训练跟踪的容器，用于承载训练运行记录与已记录模型。支持 MACHINE_LEARNING/CLASSIFICATION/REGRESSION/FORECASTING/AGENT 五种类型；AutoML 类型（分类/回归/时序预测）需同时传入 AutoMlConf、TrainingData 与 ResourceGroupId。
     * @param req CreateExperimentRequest
     * @return CreateExperimentResponse
     * @throws TencentCloudSDKException
     */
    public CreateExperimentResponse CreateExperiment(CreateExperimentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateExperiment", CreateExperimentResponse.class);
    }

    /**
     *在Studio（统一开发 IDE）的工作空间文件树中新建一个文件（Notebook/SQL/Python等），创建成功后返回文件的完整元信息。

**前置条件**
1. WorkspaceId 对应工作空间存在，且调用方为该工作空间成员；
2. ParentFolderPath 对应的父文件夹必须存在，且调用方对其有写权限（根目录传 `/`）；
3. FileName 在同一父文件夹下不能重名（含后缀比较）；
4. FileName 后缀必须与 FileType 匹配（`.ipynb`↔`NOTEBOOK_FILE`、`.sql`↔`SQL_FILE`）；
5. 需带文件内容创建时通过 Storage 传入（大文件走 COS 中转，小文件放 Storage.Content）。
     * @param req CreateFileRequest
     * @return CreateFileResponse
     * @throws TencentCloudSDKException
     */
    public CreateFileResponse CreateFile(CreateFileRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateFile", CreateFileResponse.class);
    }

    /**
     *创建文件夹
     * @param req CreateFolderRequest
     * @return CreateFolderResponse
     * @throws TencentCloudSDKException
     */
    public CreateFolderResponse CreateFolder(CreateFolderRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateFolder", CreateFolderResponse.class);
    }

    /**
     *创建存储位置
使用场景：在数据湖仓库中创建新的存储位置
     * @param req CreateLocationRequest
     * @return CreateLocationResponse
     * @throws TencentCloudSDKException
     */
    public CreateLocationResponse CreateLocation(CreateLocationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateLocation", CreateLocationResponse.class);
    }

    /**
     *创建模型接口
     * @param req CreateModelRequest
     * @return CreateModelResponse
     * @throws TencentCloudSDKException
     */
    public CreateModelResponse CreateModel(CreateModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateModel", CreateModelResponse.class);
    }

    /**
     *创建模型版本
     * @param req CreateModelVersionRequest
     * @return CreateModelVersionResponse
     * @throws TencentCloudSDKException
     */
    public CreateModelVersionResponse CreateModelVersion(CreateModelVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateModelVersion", CreateModelVersionResponse.class);
    }

    /**
     *创建SQL脚本
     * @param req CreateQueryRequest
     * @return CreateQueryResponse
     * @throws TencentCloudSDKException
     */
    public CreateQueryResponse CreateQuery(CreateQueryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateQuery", CreateQueryResponse.class);
    }

    /**
     *创建定时任务。
     * @param req CreateScheduledTaskRequest
     * @return CreateScheduledTaskResponse
     * @throws TencentCloudSDKException
     */
    public CreateScheduledTaskResponse CreateScheduledTask(CreateScheduledTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateScheduledTask", CreateScheduledTaskResponse.class);
    }

    /**
     *创建schema
     * @param req CreateSchemaRequest
     * @return CreateSchemaResponse
     * @throws TencentCloudSDKException
     */
    public CreateSchemaResponse CreateSchema(CreateSchemaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateSchema", CreateSchemaResponse.class);
    }

    /**
     *创建语义实体（YAML格式）
     * @param req CreateSemanticModelRequest
     * @return CreateSemanticModelResponse
     * @throws TencentCloudSDKException
     */
    public CreateSemanticModelResponse CreateSemanticModel(CreateSemanticModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateSemanticModel", CreateSemanticModelResponse.class);
    }

    /**
     *创建标签，支持批量创建标签及其标签值。
     * @param req CreateTagsRequest
     * @return CreateTagsResponse
     * @throws TencentCloudSDKException
     */
    public CreateTagsResponse CreateTags(CreateTagsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateTags", CreateTagsResponse.class);
    }

    /**
     *创建数据卷接口
     * @param req CreateVolumeRequest
     * @return CreateVolumeResponse
     * @throws TencentCloudSDKException
     */
    public CreateVolumeResponse CreateVolume(CreateVolumeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateVolume", CreateVolumeResponse.class);
    }

    /**
     *创建工作流
     * @param req CreateWorkflowRequest
     * @return CreateWorkflowResponse
     * @throws TencentCloudSDKException
     */
    public CreateWorkflowResponse CreateWorkflow(CreateWorkflowRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateWorkflow", CreateWorkflowResponse.class);
    }

    /**
     *创建工作空间，该接口为控制台级接口，仅支持在中心地域调用：国内站请传入 ap-guangzhou，国际站请传入 ap-singapore；其他地域调用将返回 UnsupportedRegion。
     * @param req CreateWorkspaceRequest
     * @return CreateWorkspaceResponse
     * @throws TencentCloudSDKException
     */
    public CreateWorkspaceResponse CreateWorkspace(CreateWorkspaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateWorkspace", CreateWorkspaceResponse.class);
    }

    /**
     *创建工作空间角色
     * @param req CreateWorkspaceRoleRequest
     * @return CreateWorkspaceRoleResponse
     * @throws TencentCloudSDKException
     */
    public CreateWorkspaceRoleResponse CreateWorkspaceRole(CreateWorkspaceRoleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateWorkspaceRole", CreateWorkspaceRoleResponse.class);
    }

    /**
     *删除分析空间（软删除）。AnalysisSpaceId 可通过 CreateAnalysisSpace、ListAnalysisSpaces 或 GetAnalysisSpace 获取。
     * @param req DeleteAnalysisSpaceRequest
     * @return DeleteAnalysisSpaceResponse
     * @throws TencentCloudSDKException
     */
    public DeleteAnalysisSpaceResponse DeleteAnalysisSpace(DeleteAnalysisSpaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteAnalysisSpace", DeleteAnalysisSpaceResponse.class);
    }

    /**
     *删除catalog
     * @param req DeleteCatalogRequest
     * @return DeleteCatalogResponse
     * @throws TencentCloudSDKException
     */
    public DeleteCatalogResponse DeleteCatalog(DeleteCatalogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCatalog", DeleteCatalogResponse.class);
    }

    /**
     *删除计算资源
     * @param req DeleteComputeRequest
     * @return DeleteComputeResponse
     * @throws TencentCloudSDKException
     */
    public DeleteComputeResponse DeleteCompute(DeleteComputeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteCompute", DeleteComputeResponse.class);
    }

    /**
     *删除控制台用户组，该接口为控制台级接口，仅支持在中心地域调用：国内站请传入 ap-guangzhou，国际站请传入 ap-singapore；其他地域调用将返回 UnsupportedRegion。
     * @param req DeleteConsoleGroupsRequest
     * @return DeleteConsoleGroupsResponse
     * @throws TencentCloudSDKException
     */
    public DeleteConsoleGroupsResponse DeleteConsoleGroups(DeleteConsoleGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteConsoleGroups", DeleteConsoleGroupsResponse.class);
    }

    /**
     *将文件移入回收站（软删除），同时清理该文件的版本记录与执行结果快照。

**前置条件**
1. FileId 对应文件必须存在且为活跃状态；
2. 调用方对该文件有删除权限；
3. 文件未被工作流任务引用。

**错误码（Module 均为 `Studio`）**

| 错误码（Code） | InnerCode | 描述 | 处理建议 |
| --- | --- | --- | --- |
| `MissingParameter.WorkspaceId` | 1030001 | 缺少 WorkspaceId | 请传入 WorkspaceId |
| `MissingParameter.FileId` | 1030003 | 缺少 FileId | 请传入 FileId  |
| `InvalidParameterValue.FileType` | 1030102 | FileType 取值不支持 | FileType 取 FILE/NOTEBOOK_FILE/SQL_FILE |
| `ResourceNotFound.FileNotFound` | 1030203 | 文件不存在或已删除 | 请确认 FileId |
| `ResourceInUse.FileReferencedByTask` | 1030204 | 文件被工作流任务引用，不允许删除 | 请先解除任务引用后再删除 |
| `UnauthorizedOperation.FileDeleteDenied` | 1030303 | 对该文件无删除权限 | 请联系文件负责人或空间管理员授权 |
| `InternalError` | 1030900 | 服务内部异常 | 请携带 RequestId 联系支持 |
     * @param req DeleteFileRequest
     * @return DeleteFileResponse
     * @throws TencentCloudSDKException
     */
    public DeleteFileResponse DeleteFile(DeleteFileRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteFile", DeleteFileResponse.class);
    }

    /**
     *删除文件夹
     * @param req DeleteFolderRequest
     * @return DeleteFolderResponse
     * @throws TencentCloudSDKException
     */
    public DeleteFolderResponse DeleteFolder(DeleteFolderRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteFolder", DeleteFolderResponse.class);
    }

    /**
     *删除存储位置
使用场景：删除指定的存储位置
前置条件：存储位置名称必须存在
错误码：MetaLakeNotFound - 存储位置不存在
     * @param req DeleteLocationRequest
     * @return DeleteLocationResponse
     * @throws TencentCloudSDKException
     */
    public DeleteLocationResponse DeleteLocation(DeleteLocationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteLocation", DeleteLocationResponse.class);
    }

    /**
     *删除模型
     * @param req DeleteModelRequest
     * @return DeleteModelResponse
     * @throws TencentCloudSDKException
     */
    public DeleteModelResponse DeleteModel(DeleteModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteModel", DeleteModelResponse.class);
    }

    /**
     *删除SQL脚本
     * @param req DeleteQueryRequest
     * @return DeleteQueryResponse
     * @throws TencentCloudSDKException
     */
    public DeleteQueryResponse DeleteQuery(DeleteQueryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteQuery", DeleteQueryResponse.class);
    }

    /**
     *删除定时任务。
     * @param req DeleteScheduledTaskRequest
     * @return DeleteScheduledTaskResponse
     * @throws TencentCloudSDKException
     */
    public DeleteScheduledTaskResponse DeleteScheduledTask(DeleteScheduledTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteScheduledTask", DeleteScheduledTaskResponse.class);
    }

    /**
     *删除schema
     * @param req DeleteSchemaRequest
     * @return DeleteSchemaResponse
     * @throws TencentCloudSDKException
     */
    public DeleteSchemaResponse DeleteSchema(DeleteSchemaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteSchema", DeleteSchemaResponse.class);
    }

    /**
     *删除语义实体（YAML格式）
     * @param req DeleteSemanticModelRequest
     * @return DeleteSemanticModelResponse
     * @throws TencentCloudSDKException
     */
    public DeleteSemanticModelResponse DeleteSemanticModel(DeleteSemanticModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteSemanticModel", DeleteSemanticModelResponse.class);
    }

    /**
     *删除table
     * @param req DeleteTableRequest
     * @return DeleteTableResponse
     * @throws TencentCloudSDKException
     */
    public DeleteTableResponse DeleteTable(DeleteTableRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteTable", DeleteTableResponse.class);
    }

    /**
     *批量删除标签。治理标签会转换为自定义标签而非物理删除。
     * @param req DeleteTagsRequest
     * @return DeleteTagsResponse
     * @throws TencentCloudSDKException
     */
    public DeleteTagsResponse DeleteTags(DeleteTagsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteTags", DeleteTagsResponse.class);
    }

    /**
     *删除view
     * @param req DeleteViewRequest
     * @return DeleteViewResponse
     * @throws TencentCloudSDKException
     */
    public DeleteViewResponse DeleteView(DeleteViewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteView", DeleteViewResponse.class);
    }

    /**
     *删除数据卷
     * @param req DeleteVolumeRequest
     * @return DeleteVolumeResponse
     * @throws TencentCloudSDKException
     */
    public DeleteVolumeResponse DeleteVolume(DeleteVolumeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteVolume", DeleteVolumeResponse.class);
    }

    /**
     *删除工作流
     * @param req DeleteWorkflowRequest
     * @return DeleteWorkflowResponse
     * @throws TencentCloudSDKException
     */
    public DeleteWorkflowResponse DeleteWorkflow(DeleteWorkflowRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteWorkflow", DeleteWorkflowResponse.class);
    }

    /**
     *删除工作空间
     * @param req DeleteWorkspaceRequest
     * @return DeleteWorkspaceResponse
     * @throws TencentCloudSDKException
     */
    public DeleteWorkspaceResponse DeleteWorkspace(DeleteWorkspaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteWorkspace", DeleteWorkspaceResponse.class);
    }

    /**
     *删除工作空间角色
     * @param req DeleteWorkspaceRoleRequest
     * @return DeleteWorkspaceRoleResponse
     * @throws TencentCloudSDKException
     */
    public DeleteWorkspaceRoleResponse DeleteWorkspaceRole(DeleteWorkspaceRoleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteWorkspaceRole", DeleteWorkspaceRoleResponse.class);
    }

    /**
     *下线语义实体（YAML格式）
     * @param req DisableSemanticModelRequest
     * @return DisableSemanticModelResponse
     * @throws TencentCloudSDKException
     */
    public DisableSemanticModelResponse DisableSemanticModel(DisableSemanticModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DisableSemanticModel", DisableSemanticModelResponse.class);
    }

    /**
     *上线语义实体（YAML格式）
     * @param req EnableSemanticModelRequest
     * @return EnableSemanticModelResponse
     * @throws TencentCloudSDKException
     */
    public EnableSemanticModelResponse EnableSemanticModel(EnableSemanticModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "EnableSemanticModel", EnableSemanticModelResponse.class);
    }

    /**
     *导出语义资产（YAML格式）
     * @param req ExportSemanticModelRequest
     * @return ExportSemanticModelResponse
     * @throws TencentCloudSDKException
     */
    public ExportSemanticModelResponse ExportSemanticModel(ExportSemanticModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ExportSemanticModel", ExportSemanticModelResponse.class);
    }

    /**
     *获取分析空间详情（仅基础信息，不含资源列表）。资源列表请调用 ListAnalysisSpaceResources。
     * @param req GetAnalysisSpaceRequest
     * @return GetAnalysisSpaceResponse
     * @throws TencentCloudSDKException
     */
    public GetAnalysisSpaceResponse GetAnalysisSpace(GetAnalysisSpaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetAnalysisSpace", GetAnalysisSpaceResponse.class);
    }

    /**
     *批量查询资产的标签信息。
     * @param req GetAssetTagsRequest
     * @return GetAssetTagsResponse
     * @throws TencentCloudSDKException
     */
    public GetAssetTagsResponse GetAssetTags(GetAssetTagsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetAssetTags", GetAssetTagsResponse.class);
    }

    /**
     *查询catalog详情
     * @param req GetCatalogRequest
     * @return GetCatalogResponse
     * @throws TencentCloudSDKException
     */
    public GetCatalogResponse GetCatalog(GetCatalogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetCatalog", GetCatalogResponse.class);
    }

    /**
     *查询计算资源详情
     * @param req GetComputeRequest
     * @return GetComputeResponse
     * @throws TencentCloudSDKException
     */
    public GetComputeResponse GetCompute(GetComputeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetCompute", GetComputeResponse.class);
    }

    /**
     *获取文件的元信息，可选包含文件内容，支持按版本读取历史快照。

**前置条件**
1. FileId 与 FilePath 二选一，至少传一个；同时传时以 FileId 为准；
2. 对应文件必须存在，且调用方对该文件有读权限；
3. 传 VersionId 时该版本必须存在。

**错误码（Module 均为 `Studio`）**

| 错误码（Code） | InnerCode | 描述 | 处理建议 |
| --- | --- | --- | --- |
| `MissingParameter.WorkspaceId` | 1030001 | 缺少 WorkspaceId | 请传入 WorkspaceId |
| `MissingParameter.FileId` | 1030003 | FileId 与 FilePath 同时为空 | FileId 与 FilePath 二选一，至少传一个 |
| `InvalidParameterValue.FileType` | 1030102 | FileType 取值不支持 | FileType 取 FILE/NOTEBOOK_FILE/SQL_FILE |
| `ResourceNotFound.FileNotFound` | 1030203 | 文件不存在或已删除 | 请确认 FileId 或 FilePath |
| `ResourceNotFound.FileVersionNotFound` | 1030205 | 指定的文件版本不存在 | 请确认 VersionId，或调用 ListFileVersions 获取 |
| `UnauthorizedOperation.FileReadDenied` | 1030304 | 对该文件无读权限 | 请联系文件负责人或空间管理员授权 |
| `InternalError` | 1030900 | 服务内部异常 | 请携带 RequestId 联系支持 |
     * @param req GetFileRequest
     * @return GetFileResponse
     * @throws TencentCloudSDKException
     */
    public GetFileResponse GetFile(GetFileRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetFile", GetFileResponse.class);
    }

    /**
     *获取文件内容。第一期：支持 FileId 定位
     * @param req GetFileContentRequest
     * @return GetFileContentResponse
     * @throws TencentCloudSDKException
     */
    public GetFileContentResponse GetFileContent(GetFileContentRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetFileContent", GetFileContentResponse.class);
    }

    /**
     *获取文件夹详情
     * @param req GetFolderRequest
     * @return GetFolderResponse
     * @throws TencentCloudSDKException
     */
    public GetFolderResponse GetFolder(GetFolderRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetFolder", GetFolderResponse.class);
    }

    /**
     *查询存储位置详情
使用场景：根据存储位置名获取单个存储位置的详细信息
前置条件：存储位置名称必须存在
错误码：MetaLakeNotFound - 存储位置不存在
     * @param req GetLocationRequest
     * @return GetLocationResponse
     * @throws TencentCloudSDKException
     */
    public GetLocationResponse GetLocation(GetLocationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetLocation", GetLocationResponse.class);
    }

    /**
     *获取模型详情
     * @param req GetModelRequest
     * @return GetModelResponse
     * @throws TencentCloudSDKException
     */
    public GetModelResponse GetModel(GetModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetModel", GetModelResponse.class);
    }

    /**
     *获取模型版本详情
     * @param req GetModelVersionRequest
     * @return GetModelVersionResponse
     * @throws TencentCloudSDKException
     */
    public GetModelVersionResponse GetModelVersion(GetModelVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetModelVersion", GetModelVersionResponse.class);
    }

    /**
     *获取SQL脚本详情
     * @param req GetQueryRequest
     * @return GetQueryResponse
     * @throws TencentCloudSDKException
     */
    public GetQueryResponse GetQuery(GetQueryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetQuery", GetQueryResponse.class);
    }

    /**
     *获取SQL脚本运行记录的结果
     * @param req GetQueryRunRequest
     * @return GetQueryRunResponse
     * @throws TencentCloudSDKException
     */
    public GetQueryRunResponse GetQueryRun(GetQueryRunRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetQueryRun", GetQueryRunResponse.class);
    }

    /**
     *查询schema详情
     * @param req GetSchemaRequest
     * @return GetSchemaResponse
     * @throws TencentCloudSDKException
     */
    public GetSchemaResponse GetSchema(GetSchemaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetSchema", GetSchemaResponse.class);
    }

    /**
     *查询单个语义模型详情
     * @param req GetSemanticModelRequest
     * @return GetSemanticModelResponse
     * @throws TencentCloudSDKException
     */
    public GetSemanticModelResponse GetSemanticModel(GetSemanticModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetSemanticModel", GetSemanticModelResponse.class);
    }

    /**
     *查询会话任务运行状态（支持批量）
     * @param req GetSessionStatusRequest
     * @return GetSessionStatusResponse
     * @throws TencentCloudSDKException
     */
    public GetSessionStatusResponse GetSessionStatus(GetSessionStatusRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetSessionStatus", GetSessionStatusResponse.class);
    }

    /**
     *查询table详情
     * @param req GetTableRequest
     * @return GetTableResponse
     * @throws TencentCloudSDKException
     */
    public GetTableResponse GetTable(GetTableRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetTable", GetTableResponse.class);
    }

    /**
     *批量获取表的元数据。使用场景：根据表的全名列表（catalogName.schemaName.tableName）批量获取表的详细元数据信息。前置条件：需要有对应workspace的读权限，仅返回当前workspace有权限的catalog下的表。权限校验：通过getAuthedCatalogNames获取有权限的catalogName进行过滤，不在权限范围内的表会被静默跳过。限制：FullNames最大支持20个表全名
     * @param req GetTablesRequest
     * @return GetTablesResponse
     * @throws TencentCloudSDKException
     */
    public GetTablesResponse GetTables(GetTablesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetTables", GetTablesResponse.class);
    }

    /**
     *根据标签ID和值ID批量查询标签名称和标签值，结果与请求QueryItems保持顺序对应。
     * @param req GetTagsRequest
     * @return GetTagsResponse
     * @throws TencentCloudSDKException
     */
    public GetTagsResponse GetTags(GetTagsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetTags", GetTagsResponse.class);
    }

    /**
     *查询view详情
     * @param req GetViewRequest
     * @return GetViewResponse
     * @throws TencentCloudSDKException
     */
    public GetViewResponse GetView(GetViewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetView", GetViewResponse.class);
    }

    /**
     *获取模型详情
     * @param req GetVolumeRequest
     * @return GetVolumeResponse
     * @throws TencentCloudSDKException
     */
    public GetVolumeResponse GetVolume(GetVolumeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetVolume", GetVolumeResponse.class);
    }

    /**
     *获取工作流详细信息
     * @param req GetWorkflowRequest
     * @return GetWorkflowResponse
     * @throws TencentCloudSDKException
     */
    public GetWorkflowResponse GetWorkflow(GetWorkflowRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetWorkflow", GetWorkflowResponse.class);
    }

    /**
     *查询工作流运行详情
     * @param req GetWorkflowRunRequest
     * @return GetWorkflowRunResponse
     * @throws TencentCloudSDKException
     */
    public GetWorkflowRunResponse GetWorkflowRun(GetWorkflowRunRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetWorkflowRun", GetWorkflowRunResponse.class);
    }

    /**
     *查询任务运行详情
     * @param req GetWorkflowTaskRunRequest
     * @return GetWorkflowTaskRunResponse
     * @throws TencentCloudSDKException
     */
    public GetWorkflowTaskRunResponse GetWorkflowTaskRun(GetWorkflowTaskRunRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetWorkflowTaskRun", GetWorkflowTaskRunResponse.class);
    }

    /**
     *查询工作空间详情
     * @param req GetWorkspaceRequest
     * @return GetWorkspaceResponse
     * @throws TencentCloudSDKException
     */
    public GetWorkspaceResponse GetWorkspace(GetWorkspaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GetWorkspace", GetWorkspaceResponse.class);
    }

    /**
     *批量授予实体操作权限
     * @param req GrantEntityPermissionRequest
     * @return GrantEntityPermissionResponse
     * @throws TencentCloudSDKException
     */
    public GrantEntityPermissionResponse GrantEntityPermission(GrantEntityPermissionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "GrantEntityPermission", GrantEntityPermissionResponse.class);
    }

    /**
     *终止工作流的运行
     * @param req KillWorkflowRunRequest
     * @return KillWorkflowRunResponse
     * @throws TencentCloudSDKException
     */
    public KillWorkflowRunResponse KillWorkflowRun(KillWorkflowRunRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "KillWorkflowRun", KillWorkflowRunResponse.class);
    }

    /**
     *查询分析空间列表（页码分页）。企业级共享：同企业同工作空间下的成员均可见。按创建时间倒序固定排序。
     * @param req ListAnalysisSpacesRequest
     * @return ListAnalysisSpacesResponse
     * @throws TencentCloudSDKException
     */
    public ListAnalysisSpacesResponse ListAnalysisSpaces(ListAnalysisSpacesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListAnalysisSpaces", ListAnalysisSpacesResponse.class);
    }

    /**
     *分页查询数据目录名称列表
     * @param req ListCatalogNamesRequest
     * @return ListCatalogNamesResponse
     * @throws TencentCloudSDKException
     */
    public ListCatalogNamesResponse ListCatalogNames(ListCatalogNamesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListCatalogNames", ListCatalogNamesResponse.class);
    }

    /**
     *分页获取数据目录列表
     * @param req ListCatalogsRequest
     * @return ListCatalogsResponse
     * @throws TencentCloudSDKException
     */
    public ListCatalogsResponse ListCatalogs(ListCatalogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListCatalogs", ListCatalogsResponse.class);
    }

    /**
     *查询控制台用户组成员列表，该接口为控制台级接口，仅支持在中心地域调用：国内站请传入 ap-guangzhou，国际站请传入 ap-singapore；其他地域调用将返回 UnsupportedRegion。
     * @param req ListConsoleGroupUsersRequest
     * @return ListConsoleGroupUsersResponse
     * @throws TencentCloudSDKException
     */
    public ListConsoleGroupUsersResponse ListConsoleGroupUsers(ListConsoleGroupUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListConsoleGroupUsers", ListConsoleGroupUsersResponse.class);
    }

    /**
     *查询控制台用户组列表，该接口为控制台级接口，仅支持在中心地域调用：国内站请传入 ap-guangzhou，国际站请传入 ap-singapore；其他地域调用将返回 UnsupportedRegion。
     * @param req ListConsoleGroupsRequest
     * @return ListConsoleGroupsResponse
     * @throws TencentCloudSDKException
     */
    public ListConsoleGroupsResponse ListConsoleGroups(ListConsoleGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListConsoleGroups", ListConsoleGroupsResponse.class);
    }

    /**
     *查询控制台角色列表，该接口为控制台级接口，仅支持在中心地域调用：国内站请传入 ap-guangzhou，国际站请传入 ap-singapore；其他地域调用将返回 UnsupportedRegion。
     * @param req ListConsoleRolesRequest
     * @return ListConsoleRolesResponse
     * @throws TencentCloudSDKException
     */
    public ListConsoleRolesResponse ListConsoleRoles(ListConsoleRolesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListConsoleRoles", ListConsoleRolesResponse.class);
    }

    /**
     *查询控制台用户列表，该接口为控制台级接口，仅支持在中心地域调用：国内站请传入 ap-guangzhou，国际站请传入 ap-singapore；其他地域调用将返回 UnsupportedRegion。
     * @param req ListConsoleUsersRequest
     * @return ListConsoleUsersResponse
     * @throws TencentCloudSDKException
     */
    public ListConsoleUsersResponse ListConsoleUsers(ListConsoleUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListConsoleUsers", ListConsoleUsersResponse.class);
    }

    /**
     *查询实体权限类型
     * @param req ListEntityPermissionScopesRequest
     * @return ListEntityPermissionScopesResponse
     * @throws TencentCloudSDKException
     */
    public ListEntityPermissionScopesResponse ListEntityPermissionScopes(ListEntityPermissionScopesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListEntityPermissionScopes", ListEntityPermissionScopesResponse.class);
    }

    /**
     *查询实体已授权列表
     * @param req ListEntityPermissionsRequest
     * @return ListEntityPermissionsResponse
     * @throws TencentCloudSDKException
     */
    public ListEntityPermissionsResponse ListEntityPermissions(ListEntityPermissionsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListEntityPermissions", ListEntityPermissionsResponse.class);
    }

    /**
     *查询所有支持的实体类型及显示名称
     * @param req ListEntityTypeMetasRequest
     * @return ListEntityTypeMetasResponse
     * @throws TencentCloudSDKException
     */
    public ListEntityTypeMetasResponse ListEntityTypeMetas(ListEntityTypeMetasRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListEntityTypeMetas", ListEntityTypeMetasResponse.class);
    }

    /**
     *查询特征表列表
     * @param req ListFeatureTablesRequest
     * @return ListFeatureTablesResponse
     * @throws TencentCloudSDKException
     */
    public ListFeatureTablesResponse ListFeatureTables(ListFeatureTablesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListFeatureTables", ListFeatureTablesResponse.class);
    }

    /**
     *获取文件夹和文件列表
     * @param req ListFilesRequest
     * @return ListFilesResponse
     * @throws TencentCloudSDKException
     */
    public ListFilesResponse ListFiles(ListFilesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListFiles", ListFilesResponse.class);
    }

    /**
     *分页查询存储位置列表
使用场景：分页查询数据湖仓库中的存储位置详情列表，支持模式匹配和快照分页
     * @param req ListLocationsRequest
     * @return ListLocationsResponse
     * @throws TencentCloudSDKException
     */
    public ListLocationsResponse ListLocations(ListLocationsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListLocations", ListLocationsResponse.class);
    }

    /**
     *分页获取模型信息
     * @param req ListModelsRequest
     * @return ListModelsResponse
     * @throws TencentCloudSDKException
     */
    public ListModelsResponse ListModels(ListModelsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListModels", ListModelsResponse.class);
    }

    /**
     *获取SQL脚本列表
     * @param req ListQueriesRequest
     * @return ListQueriesResponse
     * @throws TencentCloudSDKException
     */
    public ListQueriesResponse ListQueries(ListQueriesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListQueries", ListQueriesResponse.class);
    }

    /**
     *获取SQL脚本的所有运行记录
     * @param req ListQueryRunsRequest
     * @return ListQueryRunsResponse
     * @throws TencentCloudSDKException
     */
    public ListQueryRunsResponse ListQueryRuns(ListQueryRunsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListQueryRuns", ListQueryRunsResponse.class);
    }

    /**
     *获取已发布的SQL脚本列表
     * @param req ListReleasedQueriesRequest
     * @return ListReleasedQueriesResponse
     * @throws TencentCloudSDKException
     */
    public ListReleasedQueriesResponse ListReleasedQueries(ListReleasedQueriesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListReleasedQueries", ListReleasedQueriesResponse.class);
    }

    /**
     *查询执行记录列表
     * @param req ListScheduledTaskLogsRequest
     * @return ListScheduledTaskLogsResponse
     * @throws TencentCloudSDKException
     */
    public ListScheduledTaskLogsResponse ListScheduledTaskLogs(ListScheduledTaskLogsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListScheduledTaskLogs", ListScheduledTaskLogsResponse.class);
    }

    /**
     *分页查询工作空间下的定时任务列表；支持按 SessionType、AnalysisSpaceId、TaskName 过滤。返回内容包含任务的完整详情，含 SkillIds 与 MCPIds。
     * @param req ListScheduledTasksRequest
     * @return ListScheduledTasksResponse
     * @throws TencentCloudSDKException
     */
    public ListScheduledTasksResponse ListScheduledTasks(ListScheduledTasksRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListScheduledTasks", ListScheduledTasksResponse.class);
    }

    /**
     *分页查询数据库名称列表
     * @param req ListSchemaNamesRequest
     * @return ListSchemaNamesResponse
     * @throws TencentCloudSDKException
     */
    public ListSchemaNamesResponse ListSchemaNames(ListSchemaNamesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListSchemaNames", ListSchemaNamesResponse.class);
    }

    /**
     *获取schema列表
     * @param req ListSchemasRequest
     * @return ListSchemasResponse
     * @throws TencentCloudSDKException
     */
    public ListSchemasResponse ListSchemas(ListSchemasRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListSchemas", ListSchemasResponse.class);
    }

    /**
     *查询语义模型列表
     * @param req ListSemanticModelsRequest
     * @return ListSemanticModelsResponse
     * @throws TencentCloudSDKException
     */
    public ListSemanticModelsResponse ListSemanticModels(ListSemanticModelsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListSemanticModels", ListSemanticModelsResponse.class);
    }

    /**
     *分页查询数据表名称列表
     * @param req ListTableNamesRequest
     * @return ListTableNamesResponse
     * @throws TencentCloudSDKException
     */
    public ListTableNamesResponse ListTableNames(ListTableNamesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListTableNames", ListTableNamesResponse.class);
    }

    /**
     *获取table列表
     * @param req ListTablesRequest
     * @return ListTablesResponse
     * @throws TencentCloudSDKException
     */
    public ListTablesResponse ListTables(ListTablesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListTables", ListTablesResponse.class);
    }

    /**
     *查询标签列表，支持按条件过滤，包含分页功能。
     * @param req ListTagsRequest
     * @return ListTagsResponse
     * @throws TencentCloudSDKException
     */
    public ListTagsResponse ListTags(ListTagsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListTags", ListTagsResponse.class);
    }

    /**
     *分页查询视图名称列表
     * @param req ListViewNamesRequest
     * @return ListViewNamesResponse
     * @throws TencentCloudSDKException
     */
    public ListViewNamesResponse ListViewNames(ListViewNamesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListViewNames", ListViewNamesResponse.class);
    }

    /**
     *获取view列表
     * @param req ListViewsRequest
     * @return ListViewsResponse
     * @throws TencentCloudSDKException
     */
    public ListViewsResponse ListViews(ListViewsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListViews", ListViewsResponse.class);
    }

    /**
     *分页获取数据卷信息
     * @param req ListVolumesRequest
     * @return ListVolumesResponse
     * @throws TencentCloudSDKException
     */
    public ListVolumesResponse ListVolumes(ListVolumesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListVolumes", ListVolumesResponse.class);
    }

    /**
     *工作流运行列表
     * @param req ListWorkflowRunsRequest
     * @return ListWorkflowRunsResponse
     * @throws TencentCloudSDKException
     */
    public ListWorkflowRunsResponse ListWorkflowRuns(ListWorkflowRunsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListWorkflowRuns", ListWorkflowRunsResponse.class);
    }

    /**
     *查询工作流任务历史运行列表
     * @param req ListWorkflowTaskRunsRequest
     * @return ListWorkflowTaskRunsResponse
     * @throws TencentCloudSDKException
     */
    public ListWorkflowTaskRunsResponse ListWorkflowTaskRuns(ListWorkflowTaskRunsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListWorkflowTaskRuns", ListWorkflowTaskRunsResponse.class);
    }

    /**
     *查询工作流列表
     * @param req ListWorkflowsRequest
     * @return ListWorkflowsResponse
     * @throws TencentCloudSDKException
     */
    public ListWorkflowsResponse ListWorkflows(ListWorkflowsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListWorkflows", ListWorkflowsResponse.class);
    }

    /**
     *查询工作空间用户组用户列表
     * @param req ListWorkspaceGroupUsersRequest
     * @return ListWorkspaceGroupUsersResponse
     * @throws TencentCloudSDKException
     */
    public ListWorkspaceGroupUsersResponse ListWorkspaceGroupUsers(ListWorkspaceGroupUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListWorkspaceGroupUsers", ListWorkspaceGroupUsersResponse.class);
    }

    /**
     *查询工作空间用户组列表
     * @param req ListWorkspaceGroupsRequest
     * @return ListWorkspaceGroupsResponse
     * @throws TencentCloudSDKException
     */
    public ListWorkspaceGroupsResponse ListWorkspaceGroups(ListWorkspaceGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListWorkspaceGroups", ListWorkspaceGroupsResponse.class);
    }

    /**
     *查询工作空间角色列表
     * @param req ListWorkspaceRolesRequest
     * @return ListWorkspaceRolesResponse
     * @throws TencentCloudSDKException
     */
    public ListWorkspaceRolesResponse ListWorkspaceRoles(ListWorkspaceRolesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListWorkspaceRoles", ListWorkspaceRolesResponse.class);
    }

    /**
     *查询工作空间用户列表
     * @param req ListWorkspaceUsersRequest
     * @return ListWorkspaceUsersResponse
     * @throws TencentCloudSDKException
     */
    public ListWorkspaceUsersResponse ListWorkspaceUsers(ListWorkspaceUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListWorkspaceUsers", ListWorkspaceUsersResponse.class);
    }

    /**
     *查询工作空间列表，该接口为控制台级接口，仅支持在中心地域调用：国内站请传入 ap-guangzhou，国际站请传入 ap-singapore；其他地域调用将返回 UnsupportedRegion。
     * @param req ListWorkspacesRequest
     * @return ListWorkspacesResponse
     * @throws TencentCloudSDKException
     */
    public ListWorkspacesResponse ListWorkspaces(ListWorkspacesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ListWorkspaces", ListWorkspacesResponse.class);
    }

    /**
     *发布SQL脚本
     * @param req PublishQueryRequest
     * @return PublishQueryResponse
     * @throws TencentCloudSDKException
     */
    public PublishQueryResponse PublishQuery(PublishQueryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "PublishQuery", PublishQueryResponse.class);
    }

    /**
     *databuddy 产物获取接口
     * @param req ReadProductJsonRequest
     * @return ReadProductJsonResponse
     * @throws TencentCloudSDKException
     */
    public ReadProductJsonResponse ReadProductJson(ReadProductJsonRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ReadProductJson", ReadProductJsonResponse.class);
    }

    /**
     *<p>批量移除控制台用户（单次最多10个；前置校验任一不满足整体拒绝；执行阶段单个失败不中断后续删除，成败以 SuccessUins/FailItems 为准），该接口为控制台级接口，仅支持在中心地域调用：国内站请传入 ap-guangzhou，国际站请传入 ap-singapore；其他地域调用将返回 UnsupportedRegion。</p>
     * @param req RemoveConsoleUsersRequest
     * @return RemoveConsoleUsersResponse
     * @throws TencentCloudSDKException
     */
    public RemoveConsoleUsersResponse RemoveConsoleUsers(RemoveConsoleUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RemoveConsoleUsers", RemoveConsoleUsersResponse.class);
    }

    /**
     *移除工作空间用户组
     * @param req RemoveWorkspaceGroupsRequest
     * @return RemoveWorkspaceGroupsResponse
     * @throws TencentCloudSDKException
     */
    public RemoveWorkspaceGroupsResponse RemoveWorkspaceGroups(RemoveWorkspaceGroupsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RemoveWorkspaceGroups", RemoveWorkspaceGroupsResponse.class);
    }

    /**
     *<p>批量移除工作空间用户（单次最多10个；单个 UIN 失败不影响其他 UIN 移除，成败以 SuccessUins/FailItems 为准）</p>
     * @param req RemoveWorkspaceUsersRequest
     * @return RemoveWorkspaceUsersResponse
     * @throws TencentCloudSDKException
     */
    public RemoveWorkspaceUsersResponse RemoveWorkspaceUsers(RemoveWorkspaceUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RemoveWorkspaceUsers", RemoveWorkspaceUsersResponse.class);
    }

    /**
     *重跑工作流
     * @param req RerunWorkflowRunRequest
     * @return RerunWorkflowRunResponse
     * @throws TencentCloudSDKException
     */
    public RerunWorkflowRunResponse RerunWorkflowRun(RerunWorkflowRunRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RerunWorkflowRun", RerunWorkflowRunResponse.class);
    }

    /**
     *批量回收实体操作权限
     * @param req RevokeEntityPermissionRequest
     * @return RevokeEntityPermissionResponse
     * @throws TencentCloudSDKException
     */
    public RevokeEntityPermissionResponse RevokeEntityPermission(RevokeEntityPermissionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RevokeEntityPermission", RevokeEntityPermissionResponse.class);
    }

    /**
     *运行工作流
     * @param req RunWorkflowRequest
     * @return RunWorkflowResponse
     * @throws TencentCloudSDKException
     */
    public RunWorkflowResponse RunWorkflow(RunWorkflowRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "RunWorkflow", RunWorkflowResponse.class);
    }

    /**
     *资产统一搜索
     * @param req SearchAssetRequest
     * @return SearchAssetResponse
     * @throws TencentCloudSDKException
     */
    public SearchAssetResponse SearchAsset(SearchAssetRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "SearchAsset", SearchAssetResponse.class);
    }

    /**
     *启动计算资源
     * @param req StartComputeRequest
     * @return StartComputeResponse
     * @throws TencentCloudSDKException
     */
    public StartComputeResponse StartCompute(StartComputeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "StartCompute", StartComputeResponse.class);
    }

    /**
     *停止计算资源
     * @param req StopComputeRequest
     * @return StopComputeResponse
     * @throws TencentCloudSDKException
     */
    public StopComputeResponse StopCompute(StopComputeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "StopCompute", StopComputeResponse.class);
    }

    /**
     *解绑工作流Bundle信息
说明：本接口语义等同于规范动词清单中的 Detach，因兼容既有产品形态保留 Unbind 命名
     * @param req UnbindWorkflowBundleRequest
     * @return UnbindWorkflowBundleResponse
     * @throws TencentCloudSDKException
     */
    public UnbindWorkflowBundleResponse UnbindWorkflowBundle(UnbindWorkflowBundleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UnbindWorkflowBundle", UnbindWorkflowBundleResponse.class);
    }

    /**
     *更新分析空间基础信息（名称、描述、示例问题）。Name 和 Description 未传时保持不变；ExampleQuestions 为必填全量覆盖字段。资源绑定更新请调用 UpdateAnalysisSpaceResources。
     * @param req UpdateAnalysisSpaceRequest
     * @return UpdateAnalysisSpaceResponse
     * @throws TencentCloudSDKException
     */
    public UpdateAnalysisSpaceResponse UpdateAnalysisSpace(UpdateAnalysisSpaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateAnalysisSpace", UpdateAnalysisSpaceResponse.class);
    }

    /**
     *修改数据目录信息
使用场景：修改数据目录的注释，按需传入NewComment字段
前置条件：数据目录必须存在
     * @param req UpdateCatalogRequest
     * @return UpdateCatalogResponse
     * @throws TencentCloudSDKException
     */
    public UpdateCatalogResponse UpdateCatalog(UpdateCatalogRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateCatalog", UpdateCatalogResponse.class);
    }

    /**
     *更新计算资源
     * @param req UpdateComputeRequest
     * @return UpdateComputeResponse
     * @throws TencentCloudSDKException
     */
    public UpdateComputeResponse UpdateCompute(UpdateComputeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateCompute", UpdateComputeResponse.class);
    }

    /**
     *修改控制台用户组，该接口为控制台级接口，仅支持在中心地域调用：国内站请传入 ap-guangzhou，国际站请传入 ap-singapore；其他地域调用将返回 UnsupportedRegion。
     * @param req UpdateConsoleGroupRequest
     * @return UpdateConsoleGroupResponse
     * @throws TencentCloudSDKException
     */
    public UpdateConsoleGroupResponse UpdateConsoleGroup(UpdateConsoleGroupRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateConsoleGroup", UpdateConsoleGroupResponse.class);
    }

    /**
     *修改控制台用户角色，该接口为控制台级接口，仅支持在中心地域调用：国内站请传入 ap-guangzhou，国际站请传入 ap-singapore；其他地域调用将返回 UnsupportedRegion。
     * @param req UpdateConsoleUsersRequest
     * @return UpdateConsoleUsersResponse
     * @throws TencentCloudSDKException
     */
    public UpdateConsoleUsersResponse UpdateConsoleUsers(UpdateConsoleUsersRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateConsoleUsers", UpdateConsoleUsersResponse.class);
    }

    /**
     *批量更新实体操作权限
     * @param req UpdateEntityPermissionRequest
     * @return UpdateEntityPermissionResponse
     * @throws TencentCloudSDKException
     */
    public UpdateEntityPermissionResponse UpdateEntityPermission(UpdateEntityPermissionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateEntityPermission", UpdateEntityPermissionResponse.class);
    }

    /**
     *更新文件内容与运行配置（计算资源、默认 catalog/schema、参数等），返回更新后的文件元信息。

**前置条件**
1. FileId 对应文件必须存在且为活跃状态；
2. 调用方对该文件有写权限；
3. 仅更新配置时不传 Storage；仅更新内容时不传 FileConfig；
4. FileConfig.ResourceId 非空时会校验资源类型与文件类型的匹配性。

**错误码（Module 均为 `Studio`）**

| 错误码（Code） | InnerCode | 描述 | 处理建议 |
| --- | --- | --- | --- |
| `MissingParameter.WorkspaceId` | 1030001 | 缺少 WorkspaceId | 请传入 WorkspaceId |
| `MissingParameter.FileId` | 1030003 | 缺少 FileId | 请传入 FileId |
| `InvalidParameterValue.FileType` | 1030102 | FileType 取值不支持 | FileType 取 FILE/NOTEBOOK_FILE/SQL_FILE |
| `InvalidParameterValue.ResourceId` | 1030104 | 计算资源类型与文件类型不匹配 | Python/Notebook 选数据计算资源，SQL 选数据分析资源 |
| `ResourceNotFound.FileNotFound` | 1030203 | 文件不存在或已删除 | 请确认 FileId，或调用 GetFile 校验文件状态 |
| `UnauthorizedOperation.FileWriteDenied` | 1030302 | 对该文件无写权限 | 请联系文件负责人或空间管理员授权 |
| `FailedOperation.FileStorageUpdateFailed` | 1030401 | 文件内容写入存储失败 | 请稍后重试，持续失败请携带 RequestId 联系支持 |
| `InternalError` | 1030900 | 服务内部异常 | 请携带 RequestId 联系支持 |
     * @param req UpdateFileRequest
     * @return UpdateFileResponse
     * @throws TencentCloudSDKException
     */
    public UpdateFileResponse UpdateFile(UpdateFileRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateFile", UpdateFileResponse.class);
    }

    /**
     *更新文件夹（支持重命名+移动）
     * @param req UpdateFolderRequest
     * @return UpdateFolderResponse
     * @throws TencentCloudSDKException
     */
    public UpdateFolderResponse UpdateFolder(UpdateFolderRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateFolder", UpdateFolderResponse.class);
    }

    /**
     *修改函数信息
使用场景：修改函数的注释，按需传入NewComment字段
前置条件：函数必须存在
     * @param req UpdateFunctionRequest
     * @return UpdateFunctionResponse
     * @throws TencentCloudSDKException
     */
    public UpdateFunctionResponse UpdateFunction(UpdateFunctionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateFunction", UpdateFunctionResponse.class);
    }

    /**
     *修改存储位置
使用场景：修改存储位置的名称、描述或属性信息
前置条件：存储位置名称必须存在
错误码：MetaLakeNotFound - 存储位置不存在
     * @param req UpdateLocationRequest
     * @return UpdateLocationResponse
     * @throws TencentCloudSDKException
     */
    public UpdateLocationResponse UpdateLocation(UpdateLocationRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateLocation", UpdateLocationResponse.class);
    }

    /**
     *修改模型信息
使用场景：修改模型的名称或注释，按需传入NewName/NewComment字段
前置条件：模型必须存在
     * @param req UpdateModelRequest
     * @return UpdateModelResponse
     * @throws TencentCloudSDKException
     */
    public UpdateModelResponse UpdateModel(UpdateModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateModel", UpdateModelResponse.class);
    }

    /**
     *修改模型版本信息
使用场景：修改模型版本的别名或注释，按需传入对应字段
前置条件：模型版本必须存在
     * @param req UpdateModelVersionRequest
     * @return UpdateModelVersionResponse
     * @throws TencentCloudSDKException
     */
    public UpdateModelVersionResponse UpdateModelVersion(UpdateModelVersionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateModelVersion", UpdateModelVersionResponse.class);
    }

    /**
     *更新SQL脚本
     * @param req UpdateQueryRequest
     * @return UpdateQueryResponse
     * @throws TencentCloudSDKException
     */
    public UpdateQueryResponse UpdateQuery(UpdateQueryRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateQuery", UpdateQueryResponse.class);
    }

    /**
     *更新定时任务（PATCH 语义，只传需要更新的字段）。SkillIds/ModelId 变化会在下次执行时重建沙箱 Runtime；MCPIds 变化仅刷新 prompt 软引导，不重建 Runtime。三态字段（SkillIds、MCPIds）：不传保持原值、传空串清空、传非空覆盖。
     * @param req UpdateScheduledTaskRequest
     * @return UpdateScheduledTaskResponse
     * @throws TencentCloudSDKException
     */
    public UpdateScheduledTaskResponse UpdateScheduledTask(UpdateScheduledTaskRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateScheduledTask", UpdateScheduledTaskResponse.class);
    }

    /**
     *修改schema信息
使用场景：修改schema的注释，按需传入NewComment字段
前置条件：schema必须存在
     * @param req UpdateSchemaRequest
     * @return UpdateSchemaResponse
     * @throws TencentCloudSDKException
     */
    public UpdateSchemaResponse UpdateSchema(UpdateSchemaRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateSchema", UpdateSchemaResponse.class);
    }

    /**
     *更新语义实体（YAML格式）
     * @param req UpdateSemanticModelRequest
     * @return UpdateSemanticModelResponse
     * @throws TencentCloudSDKException
     */
    public UpdateSemanticModelResponse UpdateSemanticModel(UpdateSemanticModelRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateSemanticModel", UpdateSemanticModelResponse.class);
    }

    /**
     *修改表信息
使用场景：修改表的名称或注释，按需传入NewName/NewComment字段
前置条件：表必须存在
     * @param req UpdateTableRequest
     * @return UpdateTableResponse
     * @throws TencentCloudSDKException
     */
    public UpdateTableResponse UpdateTable(UpdateTableRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateTable", UpdateTableResponse.class);
    }

    /**
     *修改表字段描述
使用场景：修改表中一个或多个字段的注释
前置条件：用户需对目标表有写权限；字段名必须存在于目标表中
     * @param req UpdateTableColumnRequest
     * @return UpdateTableColumnResponse
     * @throws TencentCloudSDKException
     */
    public UpdateTableColumnResponse UpdateTableColumn(UpdateTableColumnRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateTableColumn", UpdateTableColumnResponse.class);
    }

    /**
     *修改标签基本信息和标签值。
     * @param req UpdateTagsRequest
     * @return UpdateTagsResponse
     * @throws TencentCloudSDKException
     */
    public UpdateTagsResponse UpdateTags(UpdateTagsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateTags", UpdateTagsResponse.class);
    }

    /**
     *修改视图信息
使用场景：修改视图的名称或注释，按需传入NewName/NewComment字段
前置条件：视图必须存在
     * @param req UpdateViewRequest
     * @return UpdateViewResponse
     * @throws TencentCloudSDKException
     */
    public UpdateViewResponse UpdateView(UpdateViewRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateView", UpdateViewResponse.class);
    }

    /**
     *修改数据卷信息
使用场景：修改数据卷的名称或注释，按需传入NewName/NewComment字段
前置条件：数据卷必须存在
     * @param req UpdateVolumeRequest
     * @return UpdateVolumeResponse
     * @throws TencentCloudSDKException
     */
    public UpdateVolumeResponse UpdateVolume(UpdateVolumeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateVolume", UpdateVolumeResponse.class);
    }

    /**
     *更新工作流
     * @param req UpdateWorkflowRequest
     * @return UpdateWorkflowResponse
     * @throws TencentCloudSDKException
     */
    public UpdateWorkflowResponse UpdateWorkflow(UpdateWorkflowRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateWorkflow", UpdateWorkflowResponse.class);
    }

    /**
     *修改工作空间，该接口为控制台级接口，仅支持在中心地域调用：国内站请传入 ap-guangzhou，国际站请传入 ap-singapore；其他地域调用将返回 UnsupportedRegion。
     * @param req UpdateWorkspaceRequest
     * @return UpdateWorkspaceResponse
     * @throws TencentCloudSDKException
     */
    public UpdateWorkspaceResponse UpdateWorkspace(UpdateWorkspaceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateWorkspace", UpdateWorkspaceResponse.class);
    }

    /**
     *更新工作空间用户组角色
     * @param req UpdateWorkspaceGroupsRolesRequest
     * @return UpdateWorkspaceGroupsRolesResponse
     * @throws TencentCloudSDKException
     */
    public UpdateWorkspaceGroupsRolesResponse UpdateWorkspaceGroupsRoles(UpdateWorkspaceGroupsRolesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateWorkspaceGroupsRoles", UpdateWorkspaceGroupsRolesResponse.class);
    }

    /**
     *修改工作空间用户组标签
     * @param req UpdateWorkspaceGroupsTagsRequest
     * @return UpdateWorkspaceGroupsTagsResponse
     * @throws TencentCloudSDKException
     */
    public UpdateWorkspaceGroupsTagsResponse UpdateWorkspaceGroupsTags(UpdateWorkspaceGroupsTagsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateWorkspaceGroupsTags", UpdateWorkspaceGroupsTagsResponse.class);
    }

    /**
     *更新工作空间角色
     * @param req UpdateWorkspaceRoleRequest
     * @return UpdateWorkspaceRoleResponse
     * @throws TencentCloudSDKException
     */
    public UpdateWorkspaceRoleResponse UpdateWorkspaceRole(UpdateWorkspaceRoleRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateWorkspaceRole", UpdateWorkspaceRoleResponse.class);
    }

    /**
     *修改工作空间用户角色
     * @param req UpdateWorkspaceUsersRolesRequest
     * @return UpdateWorkspaceUsersRolesResponse
     * @throws TencentCloudSDKException
     */
    public UpdateWorkspaceUsersRolesResponse UpdateWorkspaceUsersRoles(UpdateWorkspaceUsersRolesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateWorkspaceUsersRoles", UpdateWorkspaceUsersRolesResponse.class);
    }

    /**
     *修改工作空间用户标签
本接口为整体覆盖式修改：每次调用以请求中的 Tags 为准，替换指定用户的全部直绑标签，而非增量追加。
1、传入 Tags（含 TagId/TagValueId）：替换为该批标签
2、不传 Tags 或传入空数组（"Tags": []）：将清除 UserUins 中所有用户的全部直绑标签，且操作不可逆，请谨慎调用
3、多个用户将共享同一批 Tags；仅修改单个用户时，UserUins 请只传该用户
4、仅清除用户直绑（Source=1）的标签，用户从用户组继承的标签（Source=2）不受影响
     * @param req UpdateWorkspaceUsersTagsRequest
     * @return UpdateWorkspaceUsersTagsResponse
     * @throws TencentCloudSDKException
     */
    public UpdateWorkspaceUsersTagsResponse UpdateWorkspaceUsersTags(UpdateWorkspaceUsersTagsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UpdateWorkspaceUsersTags", UpdateWorkspaceUsersTagsResponse.class);
    }

}
